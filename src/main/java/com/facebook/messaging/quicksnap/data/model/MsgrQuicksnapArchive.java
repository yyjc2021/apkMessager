package com.facebook.messaging.quicksnap.data.model;

import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22364AkP;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C2WV;
import p000X.C47R;
import p000X.FKT;
import p000X.HHQ;
import p000X.HHR;
import p000X.HHS;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes7.dex */
public final class MsgrQuicksnapArchive extends C0JW {
    public long A00;
    public FKT A01;
    public MsgrQuicksnapMedia A02;
    public String A03;
    public String A04;
    public String A05;
    public List A06;
    public List A07;
    public boolean A08;
    public static final Companion Companion = new Companion();
    public static final C47R[] A0A = {null, null, null, new C2WP(HHR.A00), null, null, new C2WP(HHS.A00), C2WV.A00("com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive.PublishedStatus", FKT.values()), null};
    public static final MsgrQuicksnapArchive A09 = new MsgrQuicksnapArchive(FKT.A03, new MsgrQuicksnapMedia("", "", 0, 0), "", "", "", AnonymousClass001.A0t(), AnonymousClass001.A0t(), 0, false);

    public final class Companion {
        public final C47R serializer() {
            return HHQ.A00;
        }
    }

    public MsgrQuicksnapArchive(FKT fkt, MsgrQuicksnapMedia msgrQuicksnapMedia, String str, String str2, String str3, List list, List list2, long j, boolean z) {
        C24750yX.A0G(str, 1);
        this.A05 = str;
        this.A00 = j;
        this.A02 = msgrQuicksnapMedia;
        this.A07 = list;
        this.A04 = str2;
        this.A03 = str3;
        this.A06 = list2;
        this.A01 = fkt;
        this.A08 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MsgrQuicksnapArchive) {
                MsgrQuicksnapArchive msgrQuicksnapArchive = (MsgrQuicksnapArchive) obj;
                if (!C24750yX.areEqual(this.A05, msgrQuicksnapArchive.A05) || this.A00 != msgrQuicksnapArchive.A00 || !C24750yX.areEqual(this.A02, msgrQuicksnapArchive.A02) || !C24750yX.areEqual(this.A07, msgrQuicksnapArchive.A07) || !C24750yX.areEqual(this.A04, msgrQuicksnapArchive.A04) || !C24750yX.areEqual(this.A03, msgrQuicksnapArchive.A03) || !C24750yX.areEqual(this.A06, msgrQuicksnapArchive.A06) || this.A01 != msgrQuicksnapArchive.A01 || this.A08 != msgrQuicksnapArchive.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A06, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A04, AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A02, AbstractC22364AkP.A00(this.A00, AbstractC93734aB.A03(this.A05)))))))) + AbstractC56782gY.A02(this.A08);
    }
}
