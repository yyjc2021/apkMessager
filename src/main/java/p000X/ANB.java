package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.text.Layout;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;
import com.facebook.xapp.messaging.xma.event.OnXmaRendered;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANB implements InterfaceC22152Agc {
    public final MigColorScheme A00;
    public final AnonymousClass709 A01;
    public final InterfaceC21913AcX A02;
    public final boolean A03;
    public final InterfaceC875945w A04;
    public final InterfaceC22078AfE A05;
    public final C168087te A06;
    public final InterfaceC147926v3 A07;

    @NeverInline
    public ANB(MigColorScheme migColorScheme, InterfaceC875945w interfaceC875945w, InterfaceC22078AfE interfaceC22078AfE, InterfaceC21913AcX interfaceC21913AcX, InterfaceC147926v3 interfaceC147926v3, boolean z) {
        C18Q.A0J(1, migColorScheme, interfaceC21913AcX, interfaceC22078AfE, interfaceC875945w);
        C24750yX.A0G(interfaceC147926v3, 5);
        this.A00 = migColorScheme;
        this.A02 = interfaceC21913AcX;
        this.A05 = interfaceC22078AfE;
        this.A04 = interfaceC875945w;
        this.A07 = interfaceC147926v3;
        this.A03 = z;
        this.A01 = AnonymousClass709.A0V;
        this.A06 = new C168087te();
    }

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 48;
            case 2:
                return 64;
            default:
                return 36;
        }
    }

    public static final void A01(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf, ANB anb) {
        if (!anb.A05.Buz(view, interfaceC1519178w, c113955Wf)) {
            C18960nH.A0E("StandardDxmaRenderer", AbstractC165647oU.A0a(interfaceC1519178w));
        }
        OnXmaCtaClicked.A00(interfaceC1519178w, anb.A04, c113955Wf, null);
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x036b  */
    @Override // p000X.InterfaceC22152Agc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        AnonymousClass271 anonymousClass271;
        C1GB c1gb;
        Layout.Alignment alignment;
        C29T c29t;
        C2HE c2heA05;
        String str;
        CharSequence charSequenceA00;
        String str2;
        C2H9 c2h9A2N;
        BTI bti;
        C26T c26t;
        ArrayList arrayListA1S;
        AnonymousClass834 anonymousClass834;
        CharSequence charSequence;
        boolean z;
        C83O c83oA2N;
        C1GB c1gbA2N;
        AbstractC88894Cm abstractC88894Cm;
        C56812gb c56812gb;
        ImmutableList immutableListBuild;
        C56842ge c56842geA0m;
        String mimeTypeFromExtension;
        String scheme;
        int i2;
        Integer num;
        Integer numValueOf;
        String scheme2;
        int iA04 = AbstractC93754aD.A04(c44101wk, interfaceC21908AcS, 0);
        if (!this.A06.BZY(interfaceC21908AcS, i)) {
            return null;
        }
        C113955Wf c113955Wf = (C113955Wf) ((C131016Ek) interfaceC21908AcS).A00;
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        AnonymousClass834 anonymousClass834A00 = c113955Wf.A04 == C6FS.A1W ? null : AnonymousClass833.A00(new C21258AEn(3, fbUserSessionA0G, c113955Wf, this));
        OnXmaRendered.A00(this.A04, c113955Wf);
        C26u c26uA01 = C26D.A01(c44101wk, null, 0);
        c26uA01.A0K();
        c26uA01.A0e(270.0f);
        c26uA01.A0q(100.0f);
        MigColorScheme migColorScheme = this.A00;
        c26uA01.A1Q(AbstractC50172Iv.A04(0.0f, migColorScheme.Az7(), migColorScheme.AbE(), migColorScheme.Az7()));
        AbstractC165617oR.A1L(c26uA01, new C22428AlS(33, anonymousClass834A00, fbUserSessionA0G, c113955Wf, this));
        AbstractC165607oQ.A1M(c26uA01);
        InterfaceC22064Af0 interfaceC22064Af0 = c113955Wf.A06;
        InterfaceC22064Af0 interfaceC22064Af02 = interfaceC22064Af0;
        if (interfaceC22064Af0 != null) {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
            anonymousClass273A01.A2P(C2YR.A00(c44101wk, (C2YN) ((C166177pb) this.A02).A04.getValue(), interfaceC22064Af02, c113955Wf));
            anonymousClass271 = anonymousClass273A01.A00;
        } else if (c113955Wf.B09(C6RU.A00) != null) {
            interfaceC22064Af02 = C84R.A00;
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c44101wk, null);
            anonymousClass273A012.A2P(C2YR.A00(c44101wk, (C2YN) ((C166177pb) this.A02).A04.getValue(), interfaceC22064Af02, c113955Wf));
            anonymousClass271 = anonymousClass273A012.A00;
        } else {
            anonymousClass271 = null;
        }
        c26uA01.A2P(anonymousClass271);
        InterfaceC147926v3 interfaceC147926v3 = this.A07;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, 0, C18O.A05(enumC45451zD));
        C26u c26uA012 = C26D.A01(c44101wk, null, 0);
        AbstractC49322Fi.A00(c26uA012, c29xA00);
        Uri uri = c113955Wf.A01;
        EnumC49622Gn enumC49622Gn = uri != null ? EnumC49622Gn.FLEX_START : EnumC49622Gn.CENTER;
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c44101wk, null);
        anonymousClass273A013.A2S(enumC49622Gn);
        if (uri != null) {
            AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c44101wk, null);
            anonymousClass273A014.A0Y(0.0f);
            anonymousClass273A014.A0Z(0.0f);
            AbstractC165617oR.A1I(anonymousClass273A014, enumC45451zD);
            String string = uri.toString();
            int iA01 = c44101wk.A0E.A01(40.0f);
            String scheme3 = uri.getScheme();
            if (scheme3 == null || !scheme3.equals("content")) {
                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
                MimeTypeMap singleton = MimeTypeMap.getSingleton();
                if (fileExtensionFromUrl == null) {
                    C24750yX.A0F(fileExtensionFromUrl);
                }
                mimeTypeFromExtension = singleton.getMimeTypeFromExtension(AbstractC93754aD.A0u(Locale.US, fileExtensionFromUrl));
            } else {
                mimeTypeFromExtension = context.getContentResolver().getType(uri);
            }
            if (mimeTypeFromExtension == null) {
                mimeTypeFromExtension = "";
            }
            Integer num2 = null;
            if (!C66I.A01(uri) || (scheme2 = uri.getScheme()) == null) {
                if (C66I.A01(uri) && (scheme = uri.getScheme()) != null) {
                    boolean zEquals = scheme.equals("content");
                    i2 = 1;
                    if (zEquals) {
                        num = C0RG.A0C;
                        if (1 - num.intValue() != 0) {
                            i2 = 3;
                        }
                        numValueOf = Integer.valueOf(i2);
                        if (numValueOf != null) {
                            num2 = numValueOf;
                        }
                    }
                }
                anonymousClass273A014.A2P(new C83F(fbUserSessionA0G, migColorScheme, string, interfaceC147926v3.AyY(fbUserSessionA0G, c113955Wf, new C83B(num2, C66I.A01(uri) ? null : 0, mimeTypeFromExtension, false), 0), iA01, this.A03, false));
                c1gb = anonymousClass273A014.A00;
            } else {
                boolean zEquals2 = scheme2.equals(DGWRegionHintManager.SERVICE_KEY_MSYS);
                i2 = 1;
                if (zEquals2) {
                    num = C0RG.A01;
                }
                if (1 - num.intValue() != 0) {
                }
                numValueOf = Integer.valueOf(i2);
                if (numValueOf != null) {
                }
                anonymousClass273A014.A2P(new C83F(fbUserSessionA0G, migColorScheme, string, interfaceC147926v3.AyY(fbUserSessionA0G, c113955Wf, new C83B(num2, C66I.A01(uri) ? null : 0, mimeTypeFromExtension, false), 0), iA01, this.A03, false));
                c1gb = anonymousClass273A014.A00;
            }
        } else {
            c1gb = null;
        }
        anonymousClass273A013.A2P(c1gb);
        C26u c26uA013 = C26D.A01(c44101wk, null, 0);
        if (uri == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
            if (interfaceC22064Af0 != null) {
                c29t = C29T.A0D;
            }
            c2heA05 = C2H9.A05(c44101wk, 0);
            if (c113955Wf.B09(C6RS.A00) == null) {
                str = c113955Wf.A0E;
                if (str.length() != 0) {
                    charSequenceA00 = C22727AqX.A00(context, migColorScheme, str, true);
                } else {
                    str = c113955Wf.A0E;
                    charSequenceA00 = str;
                }
            }
            c2heA05.A2q(charSequenceA00);
            c2heA05.A2L(str);
            c2heA05.A2p(migColorScheme);
            c2heA05.A2o(c29t);
            c2heA05.A2U();
            c2heA05.A2O(alignment);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
            C18O.A13(c2heA05, enumC45451zD, anonymousClass277);
            c2heA05.A2g(3);
            if (interfaceC22064Af0 == null && uri == null) {
                c2heA05.A0s(14.0f);
            }
            AbstractC165607oQ.A1L(c26uA013, c2heA05);
            str2 = c113955Wf.A0D;
            if (str2.length() == 0) {
                str2 = c113955Wf.A0B;
            }
            if (str2.length() != 0) {
                c2h9A2N = null;
            } else {
                Layout.Alignment alignment2 = uri != null ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
                C2HE c2heA052 = C2H9.A05(c44101wk, 0);
                c2heA052.A2q(str2);
                c2heA052.A2L(str2);
                c2heA052.A2p(migColorScheme);
                c2heA052.A2W();
                c2heA052.A2V();
                c2heA052.A2O(alignment2);
                C18O.A13(c2heA052, enumC45451zD, anonymousClass277);
                c2h9A2N = c2heA052.A2N();
            }
            c26uA013.A2P(c2h9A2N);
            anonymousClass273A013.A2O(c26uA013);
            AbstractC165607oQ.A1K(c26uA012, anonymousClass273A013);
            bti = c113955Wf.A03;
            if (bti == null) {
                C26u c26uA00 = C26D.A00(c44101wk);
                c26uA00.A0T();
                c26uA00.A1B(iA04);
                c26uA00.A0G();
                C26u c26uA002 = A5k.A00(c44101wk);
                C9HV c9hv = (C9HV) bti.A01;
                C26T c26t2 = null;
                if (c9hv != null) {
                    C26u c26uA014 = C26D.A01(c44101wk, null, 0);
                    EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
                    AbstractC93744aC.A1E(c26uA014, enumC45451zD2);
                    List list2 = c9hv.A06;
                    int size = list2.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        if (list2.get(i3) != null) {
                            String strA0w = C18N.A0w(c9hv.A04, i3);
                            if (strA0w == null) {
                                immutableListBuild = ImmutableList.m410of();
                            } else {
                                List listA03 = C09O.A03(C09O.A0A(C21840AbF.A00, new C03L("entity_id=(\\d+)").A05(strA0w)));
                                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                Iterator it = listA03.iterator();
                                while (it.hasNext()) {
                                    builderA0x.add((Object) C18N.A0a(AnonymousClass001.A0h(it)));
                                }
                                immutableListBuild = builderA0x.build();
                            }
                            C24750yX.A0C(immutableListBuild);
                            AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c44101wk, null);
                            anonymousClass273A015.A0q(100.0f);
                            anonymousClass273A015.A2U();
                            C2HE c2heA053 = C2H9.A05(c44101wk, 0);
                            c2heA053.A2b();
                            c2heA053.A2U();
                            c2heA053.A2q((CharSequence) list2.get(i3));
                            c2heA053.A2p(migColorScheme);
                            c2heA053.A2g(1);
                            AbstractC165617oR.A1E(c2heA053, enumC45451zD2);
                            c2heA053.A0K();
                            anonymousClass273A015.A2O(c2heA053);
                            Number number = (Number) c9hv.A07.get(i3);
                            if (number != null) {
                                long jLongValue = number.longValue();
                                c56842geA0m = AbstractC165607oQ.A0m(fbUserSessionA0G, c44101wk);
                                c56842geA0m.A0Z(0.0f);
                                AbstractC186978qw.A03(c56842geA0m, immutableListBuild);
                                AbstractC165637oT.A1K(c56842geA0m);
                                c56842geA0m.A2S(3);
                                c56842geA0m.A2W(true);
                                c56842geA0m.A2U(migColorScheme);
                                C56832gd c56832gd = c56842geA0m.A01;
                                c56832gd.A00 = (int) jLongValue;
                                c56832gd.A0B = true;
                                c56832gd.A01 = migColorScheme.Az7();
                            } else {
                                c56842geA0m = null;
                            }
                            anonymousClass273A015.A2O(c56842geA0m);
                            Number number2 = (Number) c9hv.A05.get(i3);
                            int iAjM = migColorScheme.AjM();
                            int iCsG = migColorScheme.CsG(new C2O6(251658240, 352321535));
                            c26uA014.A0q(100.0f);
                            c26uA014.A1B(8);
                            c26uA014.A2L((CharSequence) c9hv.A03.get(i3));
                            AbstractC93744aC.A1E(anonymousClass273A015, enumC45451zD2);
                            c26uA014.A2O(anonymousClass273A015);
                            BZ8 bz8A05 = C25471Bx9.A05(c44101wk);
                            bz8A05.A2Q(number2 != null ? number2.intValue() / 100.0f : 0.0f);
                            bz8A05.A00.A02 = iCsG;
                            bz8A05.A2P(8.0f);
                            C25471Bx9 c25471Bx9 = bz8A05.A00;
                            c25471Bx9.A06 = new int[]{iAjM};
                            c25471Bx9.A05 = true;
                            bz8A05.A0q(100.0f);
                            bz8A05.A0v(6.0f);
                            c26uA014.A2O(bz8A05);
                        }
                    }
                    C2HE c2heA054 = C2H9.A05(c44101wk, 0);
                    c2heA054.A2q(c9hv.A00);
                    c2heA054.A2p(migColorScheme);
                    c2heA054.A2o(C29T.A0A);
                    c2heA054.A2V();
                    c2heA054.A2O(Layout.Alignment.ALIGN_NORMAL);
                    AbstractC93744aC.A1E(c2heA054, EnumC45451zD.A09);
                    AbstractC165617oR.A1G(c2heA054, EnumC45451zD.A07);
                    c2heA054.A1s(anonymousClass277, 14.0f);
                    AbstractC165607oQ.A1L(c26uA014, c2heA054);
                    c26t2 = c26uA014.A00;
                }
                c26uA002.A2P(c26t2);
                BTD btd = (BTD) bti.A00;
                if (btd == null) {
                    c1gbA2N = null;
                } else {
                    List<BTH> listA0s = (List) btd.A01;
                    if (btd.A03) {
                        listA0s = AbstractC12100Xa.A0s(listA0s, new C21671AVr((String) AbstractC272018e.A07(context, 66270)));
                    }
                    Integer num3 = (Integer) btd.A00;
                    int i4 = 0;
                    if (num3 == C0RG.A00) {
                        C56842ge c56842geA0m2 = AbstractC165607oQ.A0m(fbUserSessionA0G, c44101wk);
                        c56842geA0m2.A2R(A00((Integer) ((BTH) listA0s.get(0)).A00));
                        c56842geA0m2.A0G();
                        Object obj = ((BTH) listA0s.get(0)).A01;
                        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0s);
                        Iterator it2 = listA0s.iterator();
                        if (obj != null) {
                            while (it2.hasNext()) {
                                arrayListA1R.add(((BTH) it2.next()).A01);
                            }
                            c56812gb = new C56812gb(null, arrayListA1R);
                        } else {
                            while (it2.hasNext()) {
                                arrayListA1R.add(((BTH) it2.next()).A02);
                            }
                            c56812gb = new C56812gb(arrayListA1R, null);
                        }
                        c56842geA0m2.A2V(c56812gb);
                        c56842geA0m2.A2U(migColorScheme);
                        c56842geA0m2.A2S(9);
                        c56842geA0m2.A2W(true);
                        AbstractC93744aC.A1E(c56842geA0m2, enumC45451zD);
                        c1gbA2N = c56842geA0m2.A2N();
                    } else {
                        AnonymousClass273 anonymousClass273A016 = AbstractC474926y.A01(c44101wk, null);
                        anonymousClass273A016.A0G();
                        AbstractC165617oR.A1D(anonymousClass273A016, enumC45451zD);
                        EnumC45451zD enumC45451zDValueOf = EnumC45451zD.valueOf(AbstractC157637aM.A01(num3));
                        for (BTH bth : listA0s) {
                            int i5 = i4 + 1;
                            Object obj2 = bth.A01;
                            if (obj2 != null) {
                                C53362Zm c53362ZmA06 = C53352Zl.A06(c44101wk);
                                c53362ZmA06.A2P(fbUserSessionA0G);
                                c53362ZmA06.A01.A05 = new C53292Zf(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, A00((Integer) bth.A00), 0, 0, 0);
                                c53362ZmA06.A2Q(migColorScheme);
                                c53362ZmA06.A2R(ImmutableList.m411of(obj2));
                                abstractC88894Cm = c53362ZmA06;
                            } else {
                                C57392hg c57392hgA05 = C56852gf.A05(c44101wk);
                                c57392hgA05.A2Q(new C53292Zf(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, A00((Integer) bth.A00), 0, 0, 0));
                                c57392hgA05.A2R(migColorScheme);
                                String str3 = bth.A02;
                                if (str3 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                Uri uriA04 = null;
                                try {
                                    uriA04 = C0C4.A04(str3);
                                } catch (SecurityException | UnsupportedOperationException unused) {
                                }
                                c57392hgA05.A2P(uriA04);
                                abstractC88894Cm = c57392hgA05;
                            }
                            String str4 = bth.A03;
                            AbstractC88894Cm abstractC88894Cm2 = abstractC88894Cm;
                            if (str4 != null) {
                                abstractC88894Cm2 = abstractC88894Cm;
                                if (str4.length() != 0) {
                                    abstractC88894Cm2 = abstractC88894Cm;
                                    if (str4.equals("GAME")) {
                                        Drawable drawableA0A = AbstractC93754aD.A0O().A0A(EnumC34131dQ.A3r, ((AbstractC187088rA) c113955Wf).A0F ? migColorScheme.Ask() : migColorScheme.Ac0());
                                        float[] fArr = new float[8];
                                        int i6 = 0;
                                        do {
                                            long jA05 = AbstractC165617oR.A05();
                                            C24750yX.A0C(c44101wk.A0E);
                                            fArr[i6] = C2H6.A00(r4, jA05);
                                            i6++;
                                        } while (i6 < 8);
                                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                                        shapeDrawable.getPaint().setColor(migColorScheme.Az7());
                                        AnonymousClass273 anonymousClass273A017 = AbstractC474926y.A01(c44101wk, null);
                                        anonymousClass273A017.A2V();
                                        abstractC88894Cm.A0r(12.0f);
                                        anonymousClass273A017.A2O(abstractC88894Cm);
                                        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA0A, c44101wk, 0);
                                        c49312FhA0g.A2T(ImageView.ScaleType.CENTER_CROP);
                                        c49312FhA0g.A0p(30.0f);
                                        c49312FhA0g.A0a(20.0f);
                                        c49312FhA0g.A0R();
                                        c49312FhA0g.A0H();
                                        c49312FhA0g.A1Q(shapeDrawable.mutate());
                                        anonymousClass273A017.A2O(c49312FhA0g);
                                        abstractC88894Cm2 = anonymousClass273A017;
                                    }
                                }
                            }
                            if (i4 < listA0s.size() - 1) {
                                AbstractC165617oR.A1E(abstractC88894Cm2, enumC45451zDValueOf);
                            }
                            anonymousClass273A016.A2O(abstractC88894Cm2);
                            i4 = i5;
                        }
                        c1gbA2N = anonymousClass273A016.A00;
                    }
                }
                c26uA002.A2P(c1gbA2N);
                c26uA00.A2O(c26uA002);
                c26t = c26uA00.A00;
            } else {
                c26t = null;
            }
            c26uA012.A2P(c26t);
            List<C186418px> list3 = c113955Wf.A0G;
            arrayListA1S = AnonymousClass177.A1S(list3);
            for (C186418px c186418px : list3) {
                String str5 = c186418px.A02;
                EnumC78663l7 enumC78663l7 = (EnumC78663l7) c186418px.A01;
                arrayListA1S.add(new AnonymousClass834(null, C6GG.A02, null, new C21260AEp(iA04, c113955Wf, c186418px, this, fbUserSessionA0G), str5, null, enumC78663l7 != null ? AbstractC78683l9.A00(enumC78663l7) : null, true));
            }
            if (arrayListA1S.isEmpty()) {
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA1S);
                int i7 = 0;
                for (Object obj3 : arrayListA1S) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    AnonymousClass834 anonymousClass8342 = (AnonymousClass834) obj3;
                    C6GF c6gfA05 = C6GE.A05(c44101wk);
                    c6gfA05.A2P(fbUserSessionA0G);
                    c6gfA05.A29(AbstractC10760Rg.A0V("xc", i7));
                    EnumC34131dQ enumC34131dQ = anonymousClass8342.A01;
                    C6GE c6ge = c6gfA05.A01;
                    c6ge.A01 = enumC34131dQ;
                    c6ge.A03 = anonymousClass8342.A03;
                    c6gfA05.A2Q(migColorScheme);
                    CharSequence charSequence2 = anonymousClass8342.A05;
                    c6gfA05.A2R(String.valueOf(charSequence2));
                    AbstractC165617oR.A1L(c6gfA05, new C22829AsN(i7, 15, fbUserSessionA0G, this, c113955Wf));
                    c6ge.A07 = anonymousClass8342.A07;
                    if (charSequence2 == null || charSequence2.length() == 0) {
                        z = true;
                        if (enumC34131dQ == null) {
                            z = false;
                        }
                    }
                    c6ge.A06 = z;
                    c6gfA05.A0K();
                    arrayListA1S2.add(c6gfA05.A2N());
                    i7 = i8;
                }
                float fA02 = AbstractC165607oQ.A02(enumC45451zD);
                EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
                float fA022 = AbstractC165607oQ.A02(enumC45451zD3);
                float fA023 = AbstractC165607oQ.A02(enumC45451zD3);
                float fA024 = AbstractC165607oQ.A02(enumC45451zD);
                if (arrayListA1S.size() != iA04 || (!((charSequence = (anonymousClass834 = (AnonymousClass834) AbstractC12100Xa.A0W(arrayListA1S)).A05) == null || charSequence.length() == 0) || anonymousClass834.A01 == null)) {
                    C83P c83pA05 = C83O.A05(c44101wk);
                    c83pA05.A2S(arrayListA1S2);
                    c83pA05.A2Q(fA02);
                    c83pA05.A2P(fA022);
                    c83pA05.A2R(fA023);
                    c83pA05.A0s(fA024);
                    c83oA2N = c83pA05.A2N();
                } else {
                    C24750yX.A0G(fbUserSessionA0G, 1);
                    C196149Mj c196149Mj = new C196149Mj();
                    c196149Mj.A00 = fbUserSessionA0G;
                    c196149Mj.A01 = arrayListA1S2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c83oA2N = c196149Mj;
                }
            } else {
                c83oA2N = null;
            }
            return AbstractC165607oQ.A0X(c26uA01, AbstractC165607oQ.A0X(c26uA012, c83oA2N));
        }
        alignment = Layout.Alignment.ALIGN_NORMAL;
        c29t = C29T.A0C;
        c2heA05 = C2H9.A05(c44101wk, 0);
        if (c113955Wf.B09(C6RS.A00) == null) {
        }
        c2heA05.A2q(charSequenceA00);
        c2heA05.A2L(str);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2o(c29t);
        c2heA05.A2U();
        c2heA05.A2O(alignment);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        C18O.A13(c2heA05, enumC45451zD, anonymousClass2772);
        c2heA05.A2g(3);
        if (interfaceC22064Af0 == null) {
            c2heA05.A0s(14.0f);
        }
        AbstractC165607oQ.A1L(c26uA013, c2heA05);
        str2 = c113955Wf.A0D;
        if (str2.length() == 0) {
        }
        if (str2.length() != 0) {
        }
        c26uA013.A2P(c2h9A2N);
        anonymousClass273A013.A2O(c26uA013);
        AbstractC165607oQ.A1K(c26uA012, anonymousClass273A013);
        bti = c113955Wf.A03;
        if (bti == null) {
        }
        c26uA012.A2P(c26t);
        List<C186418px> list32 = c113955Wf.A0G;
        arrayListA1S = AnonymousClass177.A1S(list32);
        while (r9.hasNext()) {
        }
        if (arrayListA1S.isEmpty()) {
        }
        return AbstractC165607oQ.A0X(c26uA01, AbstractC165607oQ.A0X(c26uA012, c83oA2N));
    }
}
