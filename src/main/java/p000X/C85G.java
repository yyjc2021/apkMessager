package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.message.threadheader.event.OnThreadHeaderActionClicked;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.85G, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C85G extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C144716pH A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4H5 A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC875945w A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6Fb A07;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A08;
    public static final List A0B = AbstractC16250gj.A1H(C6FS.A2B, C6FS.A03, C6FS.A0T, C6FS.A1o, C6FS.A0b, C6FS.A23, C6FS.A0f, C6FS.A1x, C6FS.A1t, C6FS.A1E, C6FS.A0o, C6FS.A0m, C6FS.A1s, C6FS.A0V, C6FS.A0W, C6FS.A0U);
    public static final List A0C = AbstractC16250gj.A1H(C1CQ.CAN_REQUEST, C1CQ.INCOMING_REQUEST, C1CQ.OUTGOING_REQUEST, C1CQ.ARE_FRIENDS);
    public static final C273418w A09 = C273318u.A00(82505);
    public static final C41321rL A0A = (C41321rL) C272118f.A01(66086);

    public C85G() {
        super("ThreadHeaderMessageActionRowComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i != -1048037474) {
                return null;
            }
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        InterfaceC1519178w interfaceC1519178w = (InterfaceC1519178w) c89744Gn.A03[0];
        C85G c85g = (C85G) c4aq;
        FbUserSession fbUserSession = c85g.A01;
        C144716pH c144716pH = c85g.A03;
        C6Fb c6Fb = c85g.A07;
        InterfaceC875945w interfaceC875945w = c85g.A06;
        C4H5 c4h5 = c85g.A05;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, c144716pH, c6Fb, interfaceC875945w);
        C24750yX.A0G(interfaceC1519178w, 5);
        OnThreadHeaderActionClicked onThreadHeaderActionClicked = new OnThreadHeaderActionClicked();
        onThreadHeaderActionClicked.A00 = interfaceC1519178w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC875945w.Cjl(onThreadHeaderActionClicked);
        c144716pH.A01(C41681s6.A00(c41681s6), fbUserSession, null, null, interfaceC1519178w, c4h5, c6Fb, null);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x026f  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        C1GB c1gbA2N;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C85N c85n = (C85N) anonymousClass260A0I.A00();
        FbUserSession fbUserSession = this.A01;
        List<InterfaceC1519178w> list = this.A08;
        MigColorScheme migColorScheme = this.A04;
        C144716pH c144716pH = this.A03;
        C6Fb c6Fb = this.A07;
        InterfaceC875945w interfaceC875945w = this.A06;
        ThreadKey threadKey = this.A02;
        Boolean bool = c85n.A00;
        String str = c85n.A01;
        int i = this.A00;
        C4H5 c4h5 = this.A05;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(list, 2);
        C24750yX.A0G(migColorScheme, 3);
        C24750yX.A0G(c144716pH, 4);
        C24750yX.A0G(c6Fb, 5);
        C24750yX.A0G(interfaceC875945w, 6);
        C24750yX.A0G(threadKey, 7);
        if (str == null) {
            ImmutableList immutableList = c6Fb.A01;
            if (immutableList.size() > 0) {
                C85O c85o = (C85O) AbstractC272018e.A05(82001);
                Executor executor = (Executor) C272118f.A01(16421);
                AnonymousClass497 anonymousClass497 = (AnonymousClass497) C272118f.A01(65648);
                String str2 = ((C5W0) immutableList.get(0)).A06;
                C24750yX.A0C(str2);
                if (anonymousClass497.Aa9() == C0RG.A00) {
                    C1E6.A0E(new C8sM(c41681s6, 8), C2AA.A02(C85R.A00, C85O.A00(fbUserSession, (C1OB) C1C7.A02(null, fbUserSession, 16586), c85o, null, str2), c85o.A00), executor);
                }
            }
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C6FS c6fs = C6FS.A2B;
        if (list.contains(c6fs) && i != 201) {
            ImmutableList immutableList2 = c6Fb.A01;
            if (!immutableList2.isEmpty()) {
                E e = immutableList2.get(0);
                C24750yX.A0C(e);
                C5W0 c5w0 = (C5W0) e;
                Capabilities capabilities = c5w0.A04;
                if (capabilities != null) {
                    boolean z2 = capabilities.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                    boolean z3 = c5w0.A05 == C0RG.A0B;
                    C2LD c2ldA01 = c5w0.A01();
                    C24750yX.A0C(c2ldA01);
                    C1CQ c1cq = ((C6DA) c5w0.A02().A01(C6DA.A01, C6DA.A02)).A00;
                    if (c2ldA01 == C2LD.A05 || c2ldA01 == C2LD.A06) {
                        z = true;
                        boolean z4 = c1cq == C1CQ.ARE_FRIENDS;
                        if (A0C.contains(c1cq)) {
                            if (!z3) {
                            }
                        } else if (!z3) {
                            if (!z2 && z && A0A.A0A(fbUserSession) && !z4) {
                                anonymousClass273A01.A1s(AnonymousClass277.TOP, EnumC45451zD.A04.A00());
                                C6FS c6fs2 = C6FS.A0s;
                                String str3 = c5w0.A06;
                                C24750yX.A0C(str3);
                                anonymousClass273A01.A2P(AbstractC190148xT.A00(fbUserSession, c41681s6, threadKey, c144716pH, migColorScheme, c1cq, c6fs2, c4h5, interfaceC875945w, c6Fb, Long.valueOf(Long.parseLong(str3)), null, bool != null ? bool.booleanValue() : true));
                                anonymousClass273A01.A2P(AbstractC190148xT.A00(fbUserSession, c41681s6, threadKey, c144716pH, migColorScheme, null, c6fs, c4h5, interfaceC875945w, c6Fb, null, null, true));
                                C131156Fa c131156Fa = (C131156Fa) C272118f.A01(66149);
                                C6FS c6fs3 = C6FS.A0U;
                                if (list.contains(c6fs3) && c131156Fa.A01() && ((MobileConfigUnsafeContext) C131156Fa.A00(c131156Fa)).Ac4(36323045230202680L)) {
                                    c1gbA2N = AbstractC190148xT.A00(fbUserSession, c41681s6, threadKey, c144716pH, migColorScheme, null, c6fs3, c4h5, interfaceC875945w, c6Fb, null, null, true);
                                    anonymousClass273A01.A2P(c1gbA2N);
                                }
                            } else if (str == null || str.length() == 0) {
                                C114035Wo c114035WoA06 = C114025Wn.A06(c41681s6);
                                c114035WoA06.A2Q(fbUserSession);
                                c114035WoA06.A2P(2132020847);
                                c114035WoA06.A1s(AnonymousClass277.TOP, EnumC45451zD.A04.A00());
                                c114035WoA06.A2R(migColorScheme);
                                c114035WoA06.A1a(c41681s6.A06(C1GE.A03, C85G.class, "ThreadHeaderMessageActionRowComponent", new Object[]{c6fs}, -1351902487));
                                c1gbA2N = c114035WoA06.A2N();
                                anonymousClass273A01.A2P(c1gbA2N);
                            } else {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : list) {
                                    if (AbstractC12100Xa.A15(A0B, obj)) {
                                        arrayList.add(obj);
                                    }
                                }
                                ArrayList arrayListA0g = AbstractC12100Xa.A0g(arrayList);
                                arrayListA0g.add(0, C6FS.A1b);
                                C6FS c6fs4 = C6FS.A1u;
                                if (list.contains(c6fs4) && arrayListA0g.contains(c6fs)) {
                                    arrayListA0g.set(arrayListA0g.indexOf(c6fs), c6fs4);
                                }
                                anonymousClass273A01.A1s(AnonymousClass277.TOP, EnumC45451zD.A04.A00());
                                Iterator it = arrayListA0g.iterator();
                                while (it.hasNext()) {
                                    anonymousClass273A01.A2P(AbstractC190148xT.A00(fbUserSession, c41681s6, threadKey, c144716pH, migColorScheme, null, (InterfaceC1519178w) it.next(), c4h5, interfaceC875945w, c6Fb, null, str, true));
                                }
                            }
                        }
                    } else {
                        z = false;
                        if (c2ldA01 == C2LD.A0F) {
                        }
                        if (c1cq == C1CQ.ARE_FRIENDS) {
                        }
                        if (A0C.contains(c1cq)) {
                        }
                    }
                }
            }
        } else if (!list.isEmpty()) {
            anonymousClass273A01.A1s(AnonymousClass277.TOP, EnumC45451zD.A04.A00());
            for (InterfaceC1519178w interfaceC1519178w : list) {
                if (AbstractC12100Xa.A15(A0B, interfaceC1519178w)) {
                    anonymousClass273A01.A2P(AbstractC190148xT.A00(fbUserSession, c41681s6, threadKey, c144716pH, migColorScheme, null, interfaceC1519178w, c4h5, interfaceC875945w, c6Fb, null, str, true));
                }
            }
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C85N();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C85N c85n = (C85N) abstractC64162vT;
        C6Fb c6Fb = this.A07;
        C24750yX.A0G(c6Fb, 2);
        c85n.A00 = c6Fb.A01.isEmpty() ? null : true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A08, this.A05, this.A04, this.A06, this.A01, this.A07, this.A02, Integer.valueOf(this.A00)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
