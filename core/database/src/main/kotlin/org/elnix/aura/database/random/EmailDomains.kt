package org.elnix.aura.database.random

import org.elnix.aura.enumsui.onboarding.Country

public val globalEmailDomains: List<String> = listOf(
    "gmail.com",
    "outlook.com",
    "proton.me",
)

public fun emailDomainsFor(country: Country): List<String> =
    globalEmailDomains + when (country) {
        Country.France -> listOf("orange.fr", "free.fr", "laposte.net")
        Country.UnitedStates -> listOf("yahoo.com", "icloud.com", "aol.com")
        Country.Canada -> listOf("yahoo.ca", "sympatico.ca", "bell.net")
        Country.UnitedKingdom, Country.Ireland -> listOf("btinternet.com", "sky.com", "yahoo.co.uk")
        Country.Germany -> listOf("gmx.de", "web.de", "t-online.de")
        Country.Spain -> listOf("yahoo.es", "terra.es", "telefonica.net")
        Country.Italy -> listOf("libero.it", "virgilio.it", "alice.it")
        Country.Portugal -> listOf("sapo.pt", "mail.pt", "clix.pt")
        Country.Netherlands -> listOf("ziggo.nl", "kpnmail.nl", "hetnet.nl")
        Country.Belgium -> listOf("telenet.be", "skynet.be", "proximus.be")
        Country.Switzerland -> listOf("bluewin.ch", "gmx.ch", "sunrise.ch")
        Country.Austria -> listOf("gmx.at", "aon.at", "tele2.at")
        Country.Sweden -> listOf("telia.com", "comhem.se", "bredband.net")
        Country.Norway -> listOf("online.no", "broadpark.no", "start.no")
        Country.Denmark -> listOf("youmail.dk", "mail.dk", "jubii.dk")
        Country.Finland -> listOf("suomi24.fi", "luukku.com", "nic.fi")
        Country.Poland -> listOf("wp.pl", "onet.pl", "o2.pl")
        Country.CzechRepublic -> listOf("seznam.cz", "centrum.cz", "atlas.cz")
        Country.Greece -> listOf("otenet.gr", "forthnet.gr", "hol.gr")
        Country.Turkey -> listOf("mynet.com", "ttmail.com", "superonline.com")
        Country.Ukraine -> listOf("ukr.net", "i.ua", "meta.ua")
        Country.Israel -> listOf("walla.co.il", "netvision.net.il", "012.net.il")
        Country.India -> listOf("rediffmail.com", "yahoo.co.in", "indiatimes.com")
        Country.Australia -> listOf("bigpond.com", "optusnet.com.au", "yahoo.com.au")
        Country.NewZealand -> listOf("xtra.co.nz", "clear.net.nz", "vodafone.co.nz")
        Country.Japan -> listOf("yahoo.co.jp", "docomo.ne.jp", "softbank.ne.jp")
        Country.SouthKorea -> listOf("naver.com", "daum.net", "hanmail.net")
        Country.China -> listOf("qq.com", "163.com", "sina.com")
        Country.Brazil -> listOf("uol.com.br", "bol.com.br", "terra.com.br")
        Country.Mexico -> listOf("prodigy.net.mx", "terra.com.mx", "yahoo.com.mx")
        Country.Argentina -> listOf("fibertel.com.ar", "ciudad.com.ar", "yahoo.com.ar")
        Country.SouthAfrica -> listOf("mweb.co.za", "vodamail.co.za", "webmail.co.za")
        Country.Egypt -> listOf("link.net", "tedata.net", "hotmail.com")
        Country.Nigeria -> listOf("ymail.com", "icloud.com", "aol.com")
        Country.SaudiArabia -> listOf("hotmail.com", "yahoo.com", "icloud.com")
        Country.UnitedArabEmirates -> listOf("emirates.net.ae", "eim.ae", "icloud.com")
        Country.Singapore -> listOf("singnet.com.sg", "starhub.net.sg", "yahoo.com.sg")
    }
