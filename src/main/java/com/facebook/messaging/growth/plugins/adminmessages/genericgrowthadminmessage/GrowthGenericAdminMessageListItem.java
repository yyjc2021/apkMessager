package com.facebook.messaging.growth.plugins.adminmessages.genericgrowthadminmessage;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.GrowthGenericAdminMessageProperties;
import com.facebook.messaging.threadview.message.growthupsell.GrowthGenericAdminMessageData;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C197439Rr;
import p000X.C24750yX;
import p000X.C26120CSr;
import p000X.C273418w;
import p000X.C31866Euj;
import p000X.C32032Exs;
import p000X.C41681s6;
import p000X.InterfaceC22329Ajq;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GrowthGenericAdminMessageListItem {
    public C273418w A00;

    public final C32032Exs A00(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC22329Ajq interfaceC22329Ajq) {
        GrowthGenericAdminMessageData growthGenericAdminMessageData;
        String str;
        String str2;
        String str3;
        String str4;
        ImmutableList immutableList;
        String str5;
        String str6;
        int iA04 = AbstractC93754aD.A04(c41681s6, fbUserSession, 0);
        C26120CSr c26120CSr = (C26120CSr) C273418w.A0D(this.A00);
        C197439Rr c197439Rr = (C197439Rr) interfaceC22329Ajq;
        C24750yX.A0G(c197439Rr, iA04);
        GenericAdminMessageInfo genericAdminMessageInfo = c197439Rr.A00;
        if (genericAdminMessageInfo == null) {
            return null;
        }
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
        if (genericAdminMessageExtensibleData == null) {
            genericAdminMessageExtensibleData = null;
        }
        GrowthGenericAdminMessageProperties growthGenericAdminMessageProperties = (GrowthGenericAdminMessageProperties) genericAdminMessageExtensibleData;
        if (growthGenericAdminMessageProperties == null || (((str = growthGenericAdminMessageProperties.A08) == null || str.length() == 0) && (((str2 = growthGenericAdminMessageProperties.A05) == null || str2.length() == 0) && (((str3 = growthGenericAdminMessageProperties.A06) == null || str3.length() == 0) && (((str4 = growthGenericAdminMessageProperties.A07) == null || str4.length() == 0) && (((immutableList = growthGenericAdminMessageProperties.A01) == null || immutableList.isEmpty()) && ((str5 = growthGenericAdminMessageProperties.A03) == null || str5.length() == 0 || (str6 = growthGenericAdminMessageProperties.A04) == null || str6.length() == 0))))))) {
            growthGenericAdminMessageData = null;
        } else {
            String str7 = growthGenericAdminMessageProperties.A02;
            String str8 = growthGenericAdminMessageProperties.A08;
            String str9 = growthGenericAdminMessageProperties.A05;
            String str10 = growthGenericAdminMessageProperties.A06;
            String str11 = growthGenericAdminMessageProperties.A07;
            ImmutableList immutableList2 = growthGenericAdminMessageProperties.A01;
            String str12 = growthGenericAdminMessageProperties.A03;
            String str13 = growthGenericAdminMessageProperties.A04;
            boolean z = growthGenericAdminMessageProperties.A09;
            growthGenericAdminMessageData = new GrowthGenericAdminMessageData();
            growthGenericAdminMessageData.A02 = str7;
            growthGenericAdminMessageData.A00 = null;
            growthGenericAdminMessageData.A03 = str12;
            growthGenericAdminMessageData.A04 = str13;
            growthGenericAdminMessageData.A05 = str9;
            growthGenericAdminMessageData.A01 = immutableList2;
            growthGenericAdminMessageData.A06 = str10;
            growthGenericAdminMessageData.A07 = str11;
            growthGenericAdminMessageData.A09 = z;
            growthGenericAdminMessageData.A08 = str8;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        C32032Exs c32032Exs = new C32032Exs();
        C31866Euj c31866Euj = new C31866Euj(c32032Exs, c41681s6, 0, 0);
        String[] strArr = {"adminMessageText", "attachmentData", "colorScheme", "fbUserSession"};
        c31866Euj.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c31866Euj.A02 = bitSetA1D;
        c31866Euj.A01 = c32032Exs;
        c31866Euj.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32032Exs.A00 = fbUserSession;
        bitSetA1D.set(3);
        c32032Exs.A02 = c26120CSr.A01;
        bitSetA1D.set(iA04);
        c32032Exs.A03 = c197439Rr.A02;
        bitSetA1D.set(0);
        c32032Exs.A01 = growthGenericAdminMessageData;
        AbstractC93744aC.A1G(c31866Euj, bitSetA1D, strArr, 1, 4);
        return c31866Euj.A01;
    }
}
