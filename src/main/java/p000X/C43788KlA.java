package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableMap;
import com.instagram.direct.modularsync.manager.intf.MDCoreSyncConfig;
import com.instagram.direct.modularsync.manager.intf.MDCoreSyncEngineTarget;
import com.instagram.direct.modularsync.manager.intf.SyncParams;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import com.meta.foa.performancelogging.messagingready.FOAMessagingReadyLogger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.KlA */
/* loaded from: classes8.dex */
public final class C43788KlA extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2596$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43788KlA(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        super(1);
        this.f2596$t = i;
        this.A02 = obj;
        this.A00 = obj2;
        this.A01 = obj3;
        this.A04 = obj4;
        this.A05 = z;
        this.A03 = obj5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x002a  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        SyncParams syncParams;
        C49412Fr c49412FrA0g;
        Object[] objArrA1a;
        Function2 c22449Alp;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        switch (this.f2596$t) {
            case 0:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                IF8 if8 = (IF8) this.A01;
                Object[] objArr = {if8.A06, if8.A08, if8.A09, if8.A0A, if8.A07, if8.A05, if8.A03};
                Object obj2 = this.A00;
                c49412FrA0g.A02(new E4G(2, this.A04, obj2, if8, this.A02, this.A03, this.A05), objArr);
                c49412FrA0g.A02(new C22461Am1(obj2, 10), AbstractC22352AkD.A1a());
                c49412FrA0g.A02(new C22449Alp(42, obj2, if8), AbstractC93744aC.A1a(if8.A0D));
                c49412FrA0g.A02(new C22449Alp(43, obj2, if8), new Object[]{if8.A04});
                c49412FrA0g.A02(new C22449Alp(44, obj2, if8), new Object[]{if8.A0C});
                objArrA1a = new Object[]{if8.A0B};
                c22449Alp = new C22449Alp(45, obj2, if8);
                c49412FrA0g.A02(c22449Alp, objArrA1a);
                return C0Es.A00;
            case 1:
                c49412FrA0g = (C49412Fr) obj;
                C24750yX.A0G(c49412FrA0g, 0);
                Object obj3 = this.A02;
                c49412FrA0g.A00(obj3, null, new C0R7() { // from class: X.Kpv
                    @Override // p000X.C0R7, p000X.AbstractC24230xQ
                    public void A02(Object obj4, Object obj5) {
                        ((View) obj4).setTag(R.id._name_removed__res_0x7f0b0902, obj5);
                    }

                    @Override // p000X.C0R7, p000X.InterfaceC09470Kx
                    public Object get(Object obj4) {
                        return ((View) obj4).getTag(R.id._name_removed__res_0x7f0b0902);
                    }
                });
                Object obj4 = this.A00;
                c49412FrA0g.A00(obj4, null, new C0R7() { // from class: X.Kpw
                    @Override // p000X.C0R7, p000X.AbstractC24230xQ
                    public void A02(Object obj5, Object obj6) {
                        ((View) obj5).setTag(R.id._name_removed__res_0x7f0b0901, obj6);
                    }

                    @Override // p000X.C0R7, p000X.InterfaceC09470Kx
                    public Object get(Object obj5) {
                        return ((View) obj5).getTag(R.id._name_removed__res_0x7f0b0901);
                    }
                });
                c49412FrA0g.A00(obj4, null, new C0R7() { // from class: X.Kpx
                    @Override // p000X.C0R7, p000X.AbstractC24230xQ
                    public void A02(Object obj5, Object obj6) {
                        ((C37320HnQ) obj5).A05 = obj6;
                    }

                    @Override // p000X.C0R7, p000X.InterfaceC09470Kx
                    public Object get(Object obj5) {
                        return ((C37320HnQ) obj5).A05;
                    }
                });
                c49412FrA0g.A00(this.A01, null, new C0R7() { // from class: X.Kpy
                    @Override // p000X.C0R7, p000X.AbstractC24230xQ
                    public void A02(Object obj5, Object obj6) {
                        ((C37320HnQ) obj5).A02 = (InterfaceC60151UAv) obj6;
                    }

                    @Override // p000X.C0R7, p000X.InterfaceC09470Kx
                    public Object get(Object obj5) {
                        return ((C37320HnQ) obj5).A02;
                    }
                });
                c49412FrA0g.A00(this.A04, null, new C0R7() { // from class: X.Kpz
                    @Override // p000X.C0R7, p000X.AbstractC24230xQ
                    public void A02(Object obj5, Object obj6) {
                        ((C37320HnQ) obj5).A01 = (InterfaceC44428KwW) obj6;
                    }

                    @Override // p000X.C0R7, p000X.InterfaceC09470Kx
                    public Object get(Object obj5) {
                        return ((C37320HnQ) obj5).A01;
                    }
                });
                c49412FrA0g.A00(Boolean.valueOf(this.A05), false, new C0R7() { // from class: X.Kq0
                    @Override // p000X.C0R7, p000X.AbstractC24230xQ
                    public void A02(Object obj5, Object obj6) {
                        ((C37320HnQ) obj5).A06 = AnonymousClass001.A1U(obj6);
                    }

                    @Override // p000X.C0R7, p000X.InterfaceC09470Kx
                    public Object get(Object obj5) {
                        return Boolean.valueOf(((C37320HnQ) obj5).A06);
                    }
                });
                Object obj5 = this.A03;
                c49412FrA0g.A03(new C44048Kpk(9, obj3, obj5), new Object[]{obj5, obj3});
                objArrA1a = AbstractC22352AkD.A1a();
                c22449Alp = C44029KpR.A00;
                c49412FrA0g.A02(c22449Alp, objArrA1a);
                return C0Es.A00;
            case 2:
                int iA01 = AnonymousClass001.A01(obj);
                AbstractC22353AkE.A1N((C2JG) this.A02, iA01);
                if (this.A05) {
                    ImmutableList immutableList = (ImmutableList) AbstractC22352AkD.A0n(this.A01);
                    if (iA01 >= 0 && iA01 < immutableList.size()) {
                        AbstractC120835mm.A01((C479229a) this.A03, (C120855mo) this.A00, C0RG.A0C, Integer.valueOf(((EmojiSet) immutableList.get(iA01)).A02));
                    }
                } else {
                    C479229a c479229a = (C479229a) this.A03;
                    C120855mo c120855mo = (C120855mo) this.A00;
                    Integer num = C0RG.A0C;
                    C24750yX.A0I(c479229a, c120855mo);
                    C24750yX.A0G(num, 4);
                    C24750yX.A0G(c479229a.BAl(), 1);
                    c120855mo.A02(num, iA01, 0);
                }
                ((Bs8) this.A04).A07.ARf(C7VI.A00(COO.A05, RegularImmutableMap.A03));
                return C0Es.A00;
            case 3:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                C24750yX.A0G(c27484Cvt, 0);
                C9MY c9my = (C9MY) this.A04;
                C146636st c146636st = c9my.A0G;
                ImmutableList immutableList2 = c9my.A0H;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                String strA00 = c27484Cvt.A00();
                C2JG c2jg = (C2JG) this.A00;
                C2JG c2jg2 = (C2JG) this.A02;
                boolean z5 = this.A05;
                if (strA00.length() > 0) {
                    c146636st.A00(fbUserSession, new ALE(c2jg, c9my, 0), strA00, z5 ? AbstractC204819nj.A00 : C18170lm.A00);
                } else {
                    Object objA00 = c2jg.A00();
                    if (objA00 == null || !objA00.equals(immutableList2)) {
                        c2jg.A05(new C22405Al5(immutableList2, 10));
                    }
                }
                if (!strA00.equals(c2jg2.A00())) {
                    c2jg2.A05(new C22373AkZ(strA00, 33));
                }
                return C0Es.A00;
            case 4:
                C40177J3r c40177J3r = (C40177J3r) obj;
                C24750yX.A0G(c40177J3r, 0);
                MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator = (MDCoreDeltaHandlingOrchestrator) this.A04;
                MDCoreSyncConfig mDCoreSyncConfig = mDCoreDeltaHandlingOrchestrator.A03;
                SyncParams syncParams2 = mDCoreSyncConfig.A01;
                if (syncParams2 != null) {
                    Long l = c40177J3r.A01;
                    String str = ((EnumC39901Iwk) this.A02).value;
                    String str2 = syncParams2.A03;
                    String str3 = syncParams2.A05;
                    String str4 = syncParams2.A0A;
                    long j = syncParams2.A01;
                    String str5 = syncParams2.A09;
                    int i = syncParams2.A00;
                    String str6 = syncParams2.A04;
                    String str7 = syncParams2.A07;
                    boolean z6 = syncParams2.A0B;
                    String str8 = syncParams2.A06;
                    C24750yX.A0G(str2, 0);
                    AbstractC165637oT.A1P(str3, str4, str5);
                    C24750yX.A0G(str8, 10);
                    syncParams = new SyncParams();
                    syncParams.A03 = str2;
                    syncParams.A05 = str3;
                    syncParams.A0A = str4;
                    syncParams.A01 = j;
                    syncParams.A09 = str5;
                    syncParams.A00 = i;
                    syncParams.A04 = str6;
                    syncParams.A02 = l;
                    syncParams.A07 = str7;
                    syncParams.A0B = z6;
                    syncParams.A06 = str8;
                    syncParams.A08 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    syncParams = null;
                }
                boolean z7 = mDCoreSyncConfig.A04;
                boolean z8 = mDCoreSyncConfig.A05;
                MDCoreSyncEngineTarget mDCoreSyncEngineTarget = mDCoreSyncConfig.A00;
                boolean z9 = mDCoreSyncConfig.A03;
                boolean z10 = mDCoreSyncConfig.A02;
                C24750yX.A0G(mDCoreSyncEngineTarget, 3);
                MDCoreSyncConfig mDCoreSyncConfig2 = new MDCoreSyncConfig();
                mDCoreSyncConfig2.A01 = syncParams;
                mDCoreSyncConfig2.A04 = z7;
                mDCoreSyncConfig2.A05 = z8;
                mDCoreSyncConfig2.A00 = mDCoreSyncEngineTarget;
                mDCoreSyncConfig2.A03 = z9;
                mDCoreSyncConfig2.A02 = z10;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                InterfaceC60206UDl interfaceC60206UDl = (InterfaceC60206UDl) this.A03;
                if (interfaceC60206UDl != null) {
                    Long l2 = c40177J3r.A00;
                    C56714SSx c56714SSx = (C56714SSx) interfaceC60206UDl;
                    AbstractC56275RzR.A04(c56714SSx.A0A, "get_sync_info", c56714SSx);
                    if (l2 != null) {
                        C56714SSx.A00(c56714SSx, "cached_seq_id", l2.longValue());
                    }
                }
                FOAMessagingReadyLogger fOAMessagingReadyLogger = (FOAMessagingReadyLogger) this.A00;
                if (fOAMessagingReadyLogger != null) {
                    fOAMessagingReadyLogger.onGetSyncInfoEnd(c40177J3r.A00);
                }
                Long l3 = c40177J3r.A00;
                if (l3 != null) {
                    mDCoreDeltaHandlingOrchestrator.A04.triggerSyncWithSequenceId(l3.longValue(), mDCoreSyncConfig2, false);
                } else if (this.A05) {
                    if (interfaceC60206UDl != null) {
                        C56714SSx.A01((C56714SSx) interfaceC60206UDl, "resnapshot_reason", "missing_sequence_id");
                    }
                    if (fOAMessagingReadyLogger != null) {
                        fOAMessagingReadyLogger.annotateResnapshotReason("missing_sequence_id");
                    }
                    AbstractC22352AkD.A1R(this.A01);
                } else {
                    if (interfaceC60206UDl != null) {
                        C56714SSx c56714SSx2 = (C56714SSx) interfaceC60206UDl;
                        AbstractC56275RzR.A03(c56714SSx2.A0A, "get_sync_info_failure", c56714SSx2);
                        C56714SSx.A01(c56714SSx2, "fail_reason", "get_sync_info_failure");
                        c56714SSx2.A09((short) 3);
                    }
                    if (fOAMessagingReadyLogger != null) {
                        fOAMessagingReadyLogger.onGetSyncInfoFailure();
                    }
                    C24750yX.A0I("MDCoreDeltaHandlingOrchestrator", "Cannot start sync. Invalid sequence id.");
                    C18960nH.A0E("MDCoreDeltaHandlingOrchestrator", "Cannot start sync. Invalid sequence id.");
                    C41859Jqf c41859Jqf = mDCoreDeltaHandlingOrchestrator.A08;
                    C41859Jqf.A00(c41859Jqf, EnumC39834Ivf.A03);
                    c41859Jqf.A00 = -1L;
                }
                return C0Es.A00;
            case 5:
                JWN jwnA0s = AbstractC36437HSs.A0s(obj);
                boolean zA1S = AnonymousClass001.A1S(jwnA0s.A00());
                C2JG c2jg3 = (C2JG) this.A02;
                Number number = (Number) c2jg3.A00();
                int i2 = jwnA0s.A00;
                if (number != null) {
                    z = number.intValue() == i2;
                }
                if (zA1S && this.A05) {
                    z2 = true;
                    if (z) {
                    }
                } else {
                    z2 = false;
                }
                IRA ira = (IRA) this.A04;
                return IRA.A05((C120955my) this.A03, (C29X) this.A00, (C29X) this.A01, ira, jwnA0s, new C30002E4r(6, ira, c2jg3, jwnA0s), z2, ira.A0I);
            default:
                JWN jwnA0s2 = AbstractC36437HSs.A0s(obj);
                boolean zA1S2 = AnonymousClass001.A1S(jwnA0s2.A00());
                C2JG c2jg4 = (C2JG) this.A02;
                Number number2 = (Number) c2jg4.A00();
                int i3 = jwnA0s2.A00;
                if (number2 != null) {
                    z3 = number2.intValue() == i3;
                }
                if (zA1S2 && this.A05) {
                    z4 = true;
                    if (z3) {
                    }
                } else {
                    z4 = false;
                }
                IRN irn = (IRN) this.A04;
                return IRN.A05((C120955my) this.A03, (C29X) this.A00, (C29X) this.A01, irn, jwnA0s2, new C30002E4r(8, irn, c2jg4, jwnA0s2), z4, irn.A0F);
        }
    }
}
