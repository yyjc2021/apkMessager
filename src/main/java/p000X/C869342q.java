package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.BitSet;

/* renamed from: X.42q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C869342q extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MontageBucketPreview A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C869642t A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    public C869342q() {
        super("MontageThreadImageComponent");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        Object[] objArr;
        boolean zValueOf;
        int i;
        switch (c89744Gn.A01) {
            case -1336101728:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                MotionEvent motionEvent = ((C112665Pu) obj).A00;
                int iA0Q = C24750yX.A0Q(0, c41681s6, motionEvent);
                int action = motionEvent.getAction();
                if (action != 0) {
                    if ((action == iA0Q || action == 3) && c41681s6.A02 != null) {
                        objArr = new Object[iA0Q];
                        zValueOf = false;
                        objArr[0] = zValueOf;
                        c41681s6.A0S(new C52122Sr(objArr, 0), "updateState:MontageThreadImageComponent.updatePressedState");
                    }
                } else if (c41681s6.A02 != null) {
                    objArr = new Object[iA0Q];
                    zValueOf = Boolean.valueOf((boolean) iA0Q);
                    objArr[0] = zValueOf;
                    c41681s6.A0S(new C52122Sr(objArr, 0), "updateState:MontageThreadImageComponent.updatePressedState");
                }
                return false;
            case -1048037474:
                C82753sd.A02(c89744Gn.A00.A00, (C92444Ty) obj);
                return null;
            case 792338070:
                C869342q c869342q = (C869342q) c89744Gn.A00.A01;
                FbUserSession fbUserSession = c869342q.A00;
                InterfaceC78183kB interfaceC78183kB = c869342q.A04;
                MontageBucketPreview montageBucketPreview = c869342q.A01;
                C869642t c869642t = c869342q.A02;
                String str = c869342q.A06;
                C18P.A1I(fbUserSession, interfaceC78183kB);
                C24750yX.A0G(c869642t, 4);
                C272118f.A01(68015);
                if (!C18N.A1X(C1CO.A03(), 72341693241105922L)) {
                    if (montageBucketPreview != null) {
                        c869642t.A00(fbUserSession, montageBucketPreview.A03.A00, C18O.A1W(interfaceC78183kB.BJY(), EnumC51172Oe.A01));
                        return null;
                    }
                    return null;
                }
                GJB gjb = (GJB) C1C7.A02(null, fbUserSession, 99133);
                gjb.hashCode();
                C273418w.A0E(gjb.A02).execute(new HAD(gjb));
                if (montageBucketPreview != null) {
                    str = montageBucketPreview.A05.A17;
                }
                if (str == null) {
                    str = "";
                }
                C273418w.A0E(gjb.A02).execute(new RunnableC36078HDu(gjb, C24750yX.A07(str), new C22549AnT(29, fbUserSession, c869642t, interfaceC78183kB)));
                return null;
            case 1776021484:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s62 = c1gf.A00;
                MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) c89744Gn.A03[0];
                FbUserSession fbUserSession2 = ((C869342q) c4aq).A00;
                C24750yX.A0G(c41681s62, 0);
                C24750yX.A0G(fbUserSession2, 1);
                C24750yX.A0G(montageBucketPreview2, 2);
                C24750yX.A0C(c41681s62.A0C);
                long j = montageBucketPreview2.A03.A00;
                C02M.A05("MontageThreadImageComponent.prefetchAndWarmupStory", 110647171);
                C272118f.A01(68038);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340842839807988L)) {
                    ((C81053pb) AbstractC272018e.A05(65657)).A01(fbUserSession2, EnumC476227t.A04, j);
                    i = 1855320095;
                } else {
                    i = -708321907;
                }
                C02M.A00(i);
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x007f, code lost:
    
        if (r5 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01a3, code lost:
    
        if (p000X.C24750yX.areEqual(r4, "2") != false) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0197  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        Integer num;
        Integer numValueOf;
        String string;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C869742u c869742u = (C869742u) anonymousClass260A0I.A00();
        FbUserSession fbUserSession = this.A00;
        InterfaceC78183kB interfaceC78183kB = this.A04;
        MontageBucketPreview montageBucketPreview = this.A01;
        MigColorScheme migColorScheme = this.A03;
        String str = this.A05;
        boolean z = this.A07;
        boolean z2 = c869742u.A00;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 4);
        C2QS c2qs = (C2QS) AbstractC272018e.A05(68042);
        C868442g c868442g = (C868442g) C272118f.A01(99625);
        C2P2 c2p2 = (C2P2) C1C7.A02(null, fbUserSession, 68047);
        C53332Zj c53332ZjA05 = C53322Zi.A05(c41681s6);
        c53332ZjA05.A2P(fbUserSession);
        c53332ZjA05.A2Q(AbstractC53282Ze.A0A);
        c53332ZjA05.A2S(interfaceC78183kB);
        c53332ZjA05.A2R(migColorScheme);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341693239664110L);
        if ((C24750yX.areEqual(str, ConstantsKt.CAMERA_ID_BACK) || C24750yX.areEqual(str, "2")) && zAc4) {
            if ((C24750yX.areEqual(str, ConstantsKt.CAMERA_ID_BACK) || C24750yX.areEqual(str, "2")) && zAc4) {
                if (!C24750yX.areEqual(str, ConstantsKt.CAMERA_ID_BACK)) {
                }
                numValueOf = Integer.valueOf(num.intValue() == 1 ? migColorScheme.BBA() : migColorScheme.BB9());
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    C53322Zi c53322Zi = c53332ZjA05.A01;
                    c53322Zi.A00 = iIntValue;
                    c53332ZjA05.A0p(56.0f);
                    if (!z) {
                        float f = z2 ? 0.9f : 1.0f;
                        c53332ZjA05.A0k(f);
                        c53332ZjA05.A2C("montage_press");
                        c53332ZjA05.A1n(EnumC51922Rv.GLOBAL);
                        C1GE c1ge = C1GE.A03;
                        c53332ZjA05.A1i(c41681s6.A06(c1ge, C869342q.class, "MontageThreadImageComponent", null, -1336101728));
                        c53322Zi.A03 = z ? null : c41681s6.A06(c1ge, C869342q.class, "MontageThreadImageComponent", null, 792338070);
                        c53332ZjA05.A1l(montageBucketPreview != null ? c41681s6.A06(c1ge, C869342q.class, "MontageThreadImageComponent", new Object[]{montageBucketPreview}, 1776021484) : null);
                        c53332ZjA05.A1t(AnonymousClass277.RIGHT, 0.0f);
                        if (montageBucketPreview != null) {
                            boolean z3 = montageBucketPreview.A0D;
                            Context context = c41681s6.A0C;
                            if (z3) {
                                string = context.getResources().getString(2132027284);
                            } else {
                                C24750yX.A0C(context);
                                string = context.getResources().getString(montageBucketPreview.A0B ? 2132027345 : 2132027283, c2qs.A01(context, fbUserSession, montageBucketPreview));
                            }
                            C24750yX.A0C(string);
                        } else {
                            string = c41681s6.A0C.getResources().getString(C24750yX.areEqual(str, ConstantsKt.CAMERA_ID_BACK) ? 2132017764 : 2132017763);
                            C24750yX.A0F(string);
                        }
                        c53322Zi.A0A = string;
                    }
                }
                if (montageBucketPreview != null && c2p2.A00(montageBucketPreview) && montageBucketPreview.A0B && !((C2Pl) c2p2.A02.A00.get()).A00 && !zAc4) {
                    final MontageCard montageCard = montageBucketPreview.A04;
                    c53332ZjA05.A01.A04 = new InterfaceC75843di(montageCard) { // from class: X.5yv
                        public final MontageCard A00;

                        {
                            this.A00 = montageCard;
                        }

                        @Override // p000X.InterfaceC75843di
                        public C1GB AM9(FbUserSession fbUserSession2, C127155yw c127155yw) {
                            C24750yX.A0G(fbUserSession2, 0);
                            C127175yy c127175yy = new C127175yy(c127155yw.A01, new C127165yx());
                            C127165yx c127165yx = c127175yy.A01;
                            c127165yx.A00 = fbUserSession2;
                            BitSet bitSet = c127175yy.A02;
                            bitSet.set(0);
                            float f2 = c127155yw.A00;
                            c127175yy.A0p(f2);
                            c127175yy.A0a(f2);
                            c127165yx.A02 = this.A00;
                            bitSet.set(1);
                            C127185yz c127185yz = new C127185yz();
                            c127185yz.A05 = true;
                            c127165yx.A01 = c127185yz;
                            return c127175yy.A2N();
                        }
                    };
                }
            } else {
                if (!c2p2.A00(montageBucketPreview) || montageBucketPreview == null) {
                    throw C18N.A0k();
                }
                if (!zAc4) {
                    num = (!montageBucketPreview.A0B || c868442g.A01(fbUserSession, montageBucketPreview.A03.A00)) ? C0RG.A01 : C0RG.A0C;
                }
                numValueOf = Integer.valueOf(num.intValue() == 1 ? migColorScheme.BBA() : migColorScheme.BB9());
                if (numValueOf != null) {
                }
                if (montageBucketPreview != null) {
                    final MontageCard montageCard2 = montageBucketPreview.A04;
                    c53332ZjA05.A01.A04 = new InterfaceC75843di(montageCard2) { // from class: X.5yv
                        public final MontageCard A00;

                        {
                            this.A00 = montageCard2;
                        }

                        @Override // p000X.InterfaceC75843di
                        public C1GB AM9(FbUserSession fbUserSession2, C127155yw c127155yw) {
                            C24750yX.A0G(fbUserSession2, 0);
                            C127175yy c127175yy = new C127175yy(c127155yw.A01, new C127165yx());
                            C127165yx c127165yx = c127175yy.A01;
                            c127165yx.A00 = fbUserSession2;
                            BitSet bitSet = c127175yy.A02;
                            bitSet.set(0);
                            float f2 = c127155yw.A00;
                            c127175yy.A0p(f2);
                            c127175yy.A0a(f2);
                            c127165yx.A02 = this.A00;
                            bitSet.set(1);
                            C127185yz c127185yz = new C127185yz();
                            c127185yz.A05 = true;
                            c127165yx.A01 = c127185yz;
                            return c127175yy.A2N();
                        }
                    };
                }
            }
        } else if (!c2p2.A00(montageBucketPreview)) {
            if (montageBucketPreview != null) {
            }
        }
        return c53332ZjA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C869742u();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A05, Boolean.valueOf(this.A07), this.A00, this.A01, this.A02, this.A04, this.A06};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
