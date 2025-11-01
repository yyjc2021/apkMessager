package com.facebook.fbavatar.artifacto.datasource;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC08010Dg;
import p000X.AbstractC09700Me;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22359AkK;
import p000X.AbstractC42681u7;
import p000X.AbstractC62092re;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C066307b;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0NX;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22643Ap5;
import p000X.C24750yX;
import p000X.C25756CBu;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28996Dkm;
import p000X.C29009Dkz;
import p000X.C29931Lm;
import p000X.C4GJ;
import p000X.C59016Tgn;
import p000X.ECS;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;
import p000X.L7B;
import p000X.LAD;
import p000X.LBQ;

/* loaded from: classes6.dex */
public final class AvatarArtifactMsys {
    public final long A00;
    public final LAD A01;
    public final C273418w A02;
    public final C0NX A03;
    public final FbUserSession A04;

    public AvatarArtifactMsys(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 16585);
        L7B l7b = LAD.A00;
        this.A01 = new LAD((C4GJ) c29931LmA0L.get());
        this.A02 = C273318u.A00(147620);
        this.A03 = C18P.A0X();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        C273418w.A0G(this.A02);
        this.A00 = timeUnit.toMillis(30L);
    }

    public static final List A00(C25756CBu c25756CBu) {
        C066307b c066307bA14 = AbstractC22359AkK.A14(c25756CBu);
        ArrayList arrayListA1S = AnonymousClass177.A1S(c066307bA14);
        Iterator it = c066307bA14.iterator();
        while (it.hasNext()) {
            int iA00 = ((AbstractC09700Me) it).A00();
            String string = c25756CBu.mResultSet.getString(iA00, 0);
            C24750yX.A0C(string);
            String string2 = c25756CBu.mResultSet.getString(iA00, 1);
            C24750yX.A0C(string2);
            int i = (int) c25756CBu.mResultSet.getLong(iA00, 2);
            int i2 = (int) c25756CBu.mResultSet.getLong(iA00, 3);
            String string3 = c25756CBu.mResultSet.getString(iA00, 8);
            String string4 = c25756CBu.mResultSet.getString(iA00, 4);
            String string5 = c25756CBu.mResultSet.getString(iA00, 5);
            Long nullableLong = c25756CBu.mResultSet.getNullableLong(iA00, 6);
            String string6 = c25756CBu.mResultSet.getString(iA00, 7);
            String string7 = c25756CBu.mResultSet.getString(iA00, 9);
            C24750yX.A0C(string7);
            String string8 = c25756CBu.mResultSet.getString(iA00, 10);
            C24750yX.A0C(string8);
            String string9 = c25756CBu.mResultSet.getString(iA00, 11);
            Long nullableLong2 = c25756CBu.mResultSet.getNullableLong(iA00, 12);
            Long nullableLong3 = c25756CBu.mResultSet.getNullableLong(iA00, 13);
            Integer numValueOf = null;
            Integer numValueOf2 = nullableLong3 != null ? Integer.valueOf((int) nullableLong3.longValue()) : null;
            Long nullableLong4 = c25756CBu.mResultSet.getNullableLong(iA00, 14);
            Integer numValueOf3 = nullableLong4 != null ? Integer.valueOf((int) nullableLong4.longValue()) : null;
            String string10 = c25756CBu.mResultSet.getString(iA00, 15);
            C24750yX.A0C(string10);
            String string11 = c25756CBu.mResultSet.getString(iA00, 16);
            C24750yX.A0C(string11);
            String string12 = c25756CBu.mResultSet.getString(iA00, 17);
            Long nullableLong5 = c25756CBu.mResultSet.getNullableLong(iA00, 18);
            Long nullableLong6 = c25756CBu.mResultSet.getNullableLong(iA00, 19);
            Integer numValueOf4 = nullableLong6 != null ? Integer.valueOf((int) nullableLong6.longValue()) : null;
            Long nullableLong7 = c25756CBu.mResultSet.getNullableLong(iA00, 20);
            if (nullableLong7 != null) {
                numValueOf = Integer.valueOf((int) nullableLong7.longValue());
            }
            String string13 = c25756CBu.mResultSet.getString(iA00, 21);
            C24750yX.A0C(string13);
            Long nullableLong8 = c25756CBu.mResultSet.getNullableLong(iA00, 22);
            String string14 = c25756CBu.mResultSet.getString(iA00, 23);
            String string15 = c25756CBu.mResultSet.getString(iA00, 24);
            C24750yX.A0C(string15);
            arrayListA1S.add(new C22643Ap5(numValueOf2, numValueOf3, numValueOf4, numValueOf, nullableLong, nullableLong2, nullableLong5, nullableLong8, string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, i, i2));
        }
        return arrayListA1S;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(String str, String str2, List list, InterfaceC09350Kg interfaceC09350Kg, int i) throws Throwable {
        C28996Dkm c28996Dkm;
        List listA00;
        C25756CBu c25756CBu;
        if (C28996Dkm.A00(0, interfaceC09350Kg)) {
            c28996Dkm = (C28996Dkm) interfaceC09350Kg;
            int i2 = c28996Dkm.A01;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c28996Dkm.A01 = i2 - Integer.MIN_VALUE;
            } else {
                c28996Dkm = new C28996Dkm(this, interfaceC09350Kg, 0);
            }
        }
        Object objA00 = c28996Dkm.A03;
        C0AY c0ay = C0AY.A02;
        int i3 = c28996Dkm.A01;
        if (i3 == 0) {
            C0AX.A01(objA00);
            int iA06 = AbstractC08010Dg.A01.A06(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, LocationComponentCompassEngine.SENSOR_DELAY_MICROS);
            String strA0j = list.isEmpty() ? null : C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list, null);
            LAD lad = this.A01;
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(lad, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59016Tgn(lad, mailboxFutureImplA04, str, str2, strA0j, i), false);
            C0NX c0nx = this.A03;
            long j = this.A00;
            MailboxNullable mailboxNullable = new MailboxNullable(null);
            Integer numA0k = AbstractC22352AkD.A0k(iA06);
            c28996Dkm.A02 = this;
            c28996Dkm.A00 = iA06;
            c28996Dkm.A01 = 1;
            objA00 = AbstractC42681u7.A00(c28996Dkm, AbstractC22353AkE.A14(), new AvatarArtifactMsysExtensionsKt$awaitTimeout$2(mailboxFutureImplA04, c0nx, numA0k, mailboxNullable, null, j));
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        MailboxNullable mailboxNullable2 = (MailboxNullable) objA00;
        if (mailboxNullable2 == null || (c25756CBu = (C25756CBu) mailboxNullable2.value) == null || (listA00 = A00(c25756CBu)) == null) {
            listA00 = C17700kr.A00;
        }
        listA00.size();
        return listA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(InterfaceC09350Kg interfaceC09350Kg, long j) throws Throwable {
        C29009Dkz c29009DkzA01;
        ECS ecs;
        if (C29009Dkz.A03(15, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 15);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            LAD lad = this.A01;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = lad.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new LBQ(1, j, lad, mailboxFutureImplA04), false);
            C0NX c0nx = this.A03;
            long j2 = this.A00;
            c29009DkzA01.A00 = 1;
            objA00 = AbstractC42681u7.A00(c29009DkzA01, AbstractC22353AkE.A14(), new AvatarArtifactMsysExtensionsKt$awaitTimeout$2(mailboxFutureImplA04, c0nx, null, null, null, j2));
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        MailboxNullable mailboxNullable = (MailboxNullable) objA00;
        if (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null || C18N.A04(ecs) <= 0) {
            return null;
        }
        return ecs.mResultSet.getString(0, 0);
    }
}
