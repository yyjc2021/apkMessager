package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IZP extends AbstractC41979JtA {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C42026Ju5 A04;
    public J8Q A05;
    public C40642JMk A06;
    public KDA A07;
    public JY3 A08;
    public ImmutableSet A09;

    public static EditorToolsIcon A00(View view, int i) {
        return (EditorToolsIcon) AbstractC07540Bh.A02(view, i);
    }

    private void A01(LinearLayout linearLayout, EnumC34131dQ enumC34131dQ, int i) {
        AbstractC36436HSr.A1K(enumC34131dQ, AbstractC36435HSq.A0q(this.A02), (EditorToolsIcon) linearLayout.findViewById(i));
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.AbstractC41979JtA
    public View A05(ViewGroup viewGroup) {
        this.A03.get();
        FbUserSession fbUserSession = this.A00;
        boolean zA03 = C81463qK.A03(fbUserSession, this.A07.A0D.A00.A01());
        int i = C01932._name_removed__res_0x7f1e0490;
        if (zA03) {
            i = C01932._name_removed__res_0x7f1e0491;
        }
        LinearLayout linearLayout = (LinearLayout) ECH.A06(viewGroup).inflate(i, viewGroup, false);
        this.A03.get();
        boolean zA032 = C81463qK.A03(fbUserSession, this.A07.A0D.A00.A01());
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A72;
        A01(linearLayout, enumC34131dQ, R.id._name_removed__res_0x7f0b00a0);
        A01(linearLayout, enumC34131dQ, R.id._name_removed__res_0x7f0b00a1);
        A01(linearLayout, EnumC34131dQ.A7S, R.id._name_removed__res_0x7f0b00ac);
        A01(linearLayout, zA032 ? EnumC34131dQ.A7E : EnumC34131dQ.A34, R.id._name_removed__res_0x7f0b00aa);
        A01(linearLayout, EnumC34131dQ.A5G, R.id._name_removed__res_0x7f0b00a5);
        A01(linearLayout, EnumC34131dQ.A6Z, R.id._name_removed__res_0x7f0b1795);
        A01(linearLayout, EnumC34131dQ.A2I, R.id._name_removed__res_0x7f0b05f0);
        A01(linearLayout, EnumC34131dQ.A5p, R.id._name_removed__res_0x7f0b00a9);
        A01(linearLayout, EnumC34131dQ.A4r, R.id._name_removed__res_0x7f0b00a2);
        EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A3N;
        A01(linearLayout, enumC34131dQ2, R.id._name_removed__res_0x7f0b009c);
        A01(linearLayout, zA032 ? EnumC34131dQ.A08 : EnumC34131dQ.A6v, R.id._name_removed__res_0x7f0b009f);
        A01(linearLayout, EnumC34131dQ.A3u, R.id._name_removed__res_0x7f0b0d14);
        A01(linearLayout, EnumC34131dQ.A5e, R.id._name_removed__res_0x7f0b00a8);
        A01(linearLayout, EnumC34131dQ.A0p, R.id._name_removed__res_0x7f0b1729);
        A01(linearLayout, EnumC34131dQ.A2q, R.id._name_removed__res_0x7f0b1388);
        A01(linearLayout, EnumC34131dQ.A7v, R.id._name_removed__res_0x7f0b0749);
        if (zA032) {
            A01(linearLayout, EnumC34131dQ.A7W, R.id._name_removed__res_0x7f0b16a5);
            A01(linearLayout, EnumC34131dQ.A7T, R.id._name_removed__res_0x7f0b1687);
            A01(linearLayout, EnumC34131dQ.A2l, R.id._name_removed__res_0x7f0b0ed2);
            A01(linearLayout, EnumC34131dQ.A26, R.id._name_removed__res_0x7f0b168b);
        }
        C4MP c4mpA0W = AbstractC36436HSr.A0W(this.A01);
        C6HV c6hv = super.A05.A01.A0A;
        C41842JqN c41842JqN = new C41842JqN(this);
        JMZ jmz = new JMZ(this);
        ImmutableSet immutableSet = this.A09;
        AbstractC272018e.A0F(c4mpA0W);
        try {
            C42026Ju5 c42026Ju5 = new C42026Ju5();
            c42026Ju5.A07 = C271918d.A00(552);
            c42026Ju5.A0D = C271918d.A00(553);
            c42026Ju5.A06 = C271918d.A00(551);
            c42026Ju5.A08 = C271918d.A00(147847);
            c42026Ju5.A0E = C271918d.A00(68318);
            C271918d c271918dA00 = C271918d.A00(83179);
            c42026Ju5.A0B = c271918dA00;
            c42026Ju5.A0C = C271818c.A00(83181);
            C271818c c271818cA00 = C271818c.A00(83182);
            c42026Ju5.A09 = c271818cA00;
            c42026Ju5.A0A = C271818c.A00(16710);
            c42026Ju5.A05 = C271918d.A00(69308);
            c42026Ju5.A0d = EnumC39851Ivw.A0I;
            c42026Ju5.A00 = 1;
            Integer num = C0RG.A00;
            c42026Ju5.A0h = num;
            c42026Ju5.A04 = fbUserSession;
            c42026Ju5.A01 = linearLayout.getContext();
            c42026Ju5.A03 = linearLayout;
            c42026Ju5.A0L = c6hv;
            c42026Ju5.A0G = c41842JqN;
            c42026Ju5.A0F = jmz;
            c42026Ju5.A02 = linearLayout.getResources();
            c42026Ju5.A0g = immutableSet;
            EditorToolsIcon editorToolsIconA00 = A00(linearLayout, R.id._name_removed__res_0x7f0b00a0);
            c42026Ju5.A0O = editorToolsIconA00;
            EditorToolsIcon editorToolsIconA002 = A00(linearLayout, R.id._name_removed__res_0x7f0b00a1);
            c42026Ju5.A0P = editorToolsIconA002;
            EditorToolsIcon editorToolsIconA003 = A00(linearLayout, R.id._name_removed__res_0x7f0b00a2);
            c42026Ju5.A0Q = editorToolsIconA003;
            EditorToolsIcon editorToolsIconA004 = A00(linearLayout, R.id._name_removed__res_0x7f0b00ac);
            c42026Ju5.A0U = editorToolsIconA004;
            EditorToolsIcon editorToolsIconA005 = A00(linearLayout, R.id._name_removed__res_0x7f0b00aa);
            c42026Ju5.A0T = editorToolsIconA005;
            EditorToolsIcon editorToolsIconA006 = A00(linearLayout, R.id._name_removed__res_0x7f0b00a5);
            c42026Ju5.A0Z = editorToolsIconA006;
            EditorToolsIcon editorToolsIconA007 = A00(linearLayout, R.id._name_removed__res_0x7f0b05f0);
            c42026Ju5.A0V = editorToolsIconA007;
            EditorToolsIcon editorToolsIconA008 = A00(linearLayout, R.id._name_removed__res_0x7f0b1795);
            c42026Ju5.A0c = editorToolsIconA008;
            EditorToolsIcon editorToolsIconA009 = A00(linearLayout, R.id._name_removed__res_0x7f0b00a9);
            c42026Ju5.A0S = editorToolsIconA009;
            EditorToolsIcon editorToolsIconA0010 = A00(linearLayout, R.id._name_removed__res_0x7f0b009c);
            c42026Ju5.A0M = editorToolsIconA0010;
            EditorToolsIcon editorToolsIconA0011 = A00(linearLayout, R.id._name_removed__res_0x7f0b009f);
            c42026Ju5.A0N = editorToolsIconA0011;
            c42026Ju5.A0X = A00(linearLayout, R.id._name_removed__res_0x7f0b0d14);
            EditorToolsIcon editorToolsIconA0012 = A00(linearLayout, R.id._name_removed__res_0x7f0b1729);
            c42026Ju5.A0b = editorToolsIconA0012;
            EditorToolsIcon editorToolsIconA0013 = A00(linearLayout, R.id._name_removed__res_0x7f0b1388);
            c42026Ju5.A0a = editorToolsIconA0013;
            EditorToolsIcon editorToolsIconA0014 = A00(linearLayout, R.id._name_removed__res_0x7f0b00a8);
            c42026Ju5.A0R = editorToolsIconA0014;
            EditorToolsIcon editorToolsIconA0015 = A00(linearLayout, R.id._name_removed__res_0x7f0b0749);
            c42026Ju5.A0W = editorToolsIconA0015;
            c42026Ju5.A0Y = (EditorToolsIcon) linearLayout.findViewById(R.id._name_removed__res_0x7f0b0ed2);
            ImmutableList.Builder builder = ImmutableList.builder();
            boolean zA09 = ((C81463qK) c271918dA00.get()).A09(fbUserSession, jmz.A00.A05.A01.A0B.A05, c6hv);
            if (zA09) {
                builder.add((Object) editorToolsIconA0015);
            } else {
                builder.add((Object) editorToolsIconA00);
            }
            builder.add((Object) editorToolsIconA004);
            boolean zA04 = C6HW.A04(c6hv);
            boolean zA1X = C18N.A1X(C81463qK.A00((C81463qK) c271918dA00.get()), 2342157112320729195L);
            if (!zA04) {
                if (zA1X && !immutableSet.contains(EnumC84593wU.A0G)) {
                    builder.add((Object) editorToolsIconA005);
                }
                builder.add((Object) editorToolsIconA006);
                if (zA09) {
                    builder.add((Object) editorToolsIconA002);
                }
                builder.add((Object) editorToolsIconA0011);
                if (!C6HW.A03(c6hv)) {
                    builder.add((Object) editorToolsIconA007);
                }
                if (C18N.A1X(C81463qK.A00((C81463qK) c271918dA00.get()), 2342157112320467047L) && !immutableSet.contains(EnumC84593wU.A03)) {
                    c271918dA00.get();
                    if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72340842836858830L)) {
                        builder.add((Object) editorToolsIconA003);
                        builder.add((Object) editorToolsIconA0010);
                    }
                }
                if (c6hv != C6HV.A0B) {
                    builder.add((Object) editorToolsIconA008);
                    if (C18N.A1X(C81463qK.A00((C81463qK) c271918dA00.get()), 2342157112320729195L) && !immutableSet.contains(EnumC84593wU.A0G)) {
                        builder.add((Object) editorToolsIconA009);
                    }
                }
                c271818cA00.get();
                C24750yX.A0G(fbUserSession, 0);
                C24750yX.A0G(c6hv, 1);
                D21.A00.contains(c6hv);
                if (C42026Ju5.A08(c42026Ju5, c6hv)) {
                    builder.add((Object) editorToolsIconA0014);
                }
                if (C42026Ju5.A07(c42026Ju5)) {
                    builder.add((Object) editorToolsIconA0012);
                }
                boolean z = false;
                if (!C42026Ju5.A06(c42026Ju5) && C18N.A1X(AbstractC36438HSt.A0l(c42026Ju5.A0B), 2342157112320598121L) && !C6HW.A04(c6hv)) {
                    z = true;
                }
                if (z) {
                    builder.add((Object) editorToolsIconA0013);
                }
            } else if (zA1X && !immutableSet.contains(EnumC84593wU.A0G)) {
                builder.add((Object) editorToolsIconA005);
            }
            c42026Ju5.A0e = builder.build();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A04 = c42026Ju5;
            ViewOnClickListenerC42210JzT viewOnClickListenerC42210JzT = new ViewOnClickListenerC42210JzT(c42026Ju5);
            C4GG it = c42026Ju5.A0e.iterator();
            while (it.hasNext()) {
                EditorToolsIcon editorToolsIcon = (EditorToolsIcon) it.next();
                editorToolsIcon.setOnClickListener(viewOnClickListenerC42210JzT);
                editorToolsIcon.A0J(-1);
            }
            EditorToolsIcon editorToolsIcon2 = c42026Ju5.A0Y;
            if (editorToolsIcon2 != null) {
                editorToolsIcon2.setOnClickListener(viewOnClickListenerC42210JzT);
                editorToolsIcon2.A0J(-1);
            }
            C4MP c4mpA0t = AbstractC36435HSq.A0t(c42026Ju5.A07);
            FbUserSession fbUserSession2 = c42026Ju5.A04;
            LinearLayout linearLayout2 = c42026Ju5.A03;
            C40633JMb c40633JMb = new C40633JMb(c42026Ju5);
            AbstractC272018e.A0F(c4mpA0t);
            KDF kdf = new KDF();
            kdf.A03 = C271818c.A00(16710);
            kdf.A04 = C271918d.A00(68318);
            kdf.A02 = fbUserSession2;
            Context context = linearLayout2.getContext();
            kdf.A00 = context;
            kdf.A05 = c40633JMb;
            Resources resources = linearLayout2.getResources();
            kdf.A01 = resources;
            kdf.A07 = A00(linearLayout2, R.id._name_removed__res_0x7f0b06f6);
            kdf.A08 = A00(linearLayout2, R.id._name_removed__res_0x7f0b06f8);
            kdf.A09 = A00(linearLayout2, R.id._name_removed__res_0x7f0b06f9);
            kdf.A06 = A00(linearLayout2, R.id._name_removed__res_0x7f0b06f4);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c42026Ju5.A0I = kdf;
            ViewOnClickListenerC42211JzU viewOnClickListenerC42211JzU = new ViewOnClickListenerC42211JzU(kdf);
            EditorToolsIcon editorToolsIcon3 = kdf.A07;
            editorToolsIcon3.setOnClickListener(viewOnClickListenerC42211JzU);
            EditorToolsIcon editorToolsIcon4 = kdf.A08;
            editorToolsIcon4.setOnClickListener(viewOnClickListenerC42211JzU);
            EditorToolsIcon editorToolsIcon5 = kdf.A09;
            editorToolsIcon5.setOnClickListener(viewOnClickListenerC42211JzU);
            EditorToolsIcon editorToolsIcon6 = kdf.A06;
            editorToolsIcon6.setOnClickListener(viewOnClickListenerC42211JzU);
            FbUserSession fbUserSession3 = kdf.A02;
            editorToolsIcon3.A0K(fbUserSession3);
            editorToolsIcon4.A0K(fbUserSession3);
            editorToolsIcon5.A0K(fbUserSession3);
            editorToolsIcon6.A0K(fbUserSession3);
            AbstractC36436HSr.A1K(EnumC34131dQ.A1K, AbstractC36435HSq.A0q(kdf.A03), editorToolsIcon3);
            editorToolsIcon3.A0J(-1);
            AbstractC36436HSr.A1K(EnumC34131dQ.A34, AbstractC36435HSq.A0q(kdf.A03), editorToolsIcon4);
            editorToolsIcon4.A0J(-1);
            AbstractC36436HSr.A1K(EnumC34131dQ.A2w, AbstractC36435HSq.A0q(kdf.A03), editorToolsIcon5);
            editorToolsIcon5.A0J(-1);
            AbstractC36436HSr.A1K(EnumC34131dQ.A0e, AbstractC36435HSq.A0q(kdf.A03), editorToolsIcon6);
            editorToolsIcon6.A0J(-1);
            ((C470925g) kdf.A04.get()).A00 = new KE5(fbUserSession3, kdf);
            C4MP c4mpA0W2 = AbstractC36436HSr.A0W(c42026Ju5.A0D);
            C40634JMc c40634JMc = new C40634JMc(c42026Ju5);
            C6HV c6hv2 = c42026Ju5.A0L;
            JMZ jmz2 = c42026Ju5.A0F;
            C6HZ c6hzA06 = jmz2 != null ? jmz2.A00.A06() : null;
            AbstractC272018e.A0F(c4mpA0W2);
            KDG kdg = new KDG();
            kdg.A06 = C271918d.A00(68318);
            kdg.A05 = C271918d.A00(83179);
            kdg.A04 = C271818c.A00(16710);
            kdg.A03 = fbUserSession2;
            kdg.A01 = context;
            kdg.A07 = c40634JMc;
            kdg.A02 = resources;
            kdg.A0A = A00(linearLayout2, R.id._name_removed__res_0x7f0b1687);
            kdg.A0B = A00(linearLayout2, R.id._name_removed__res_0x7f0b16a5);
            kdg.A0C = (EditorToolsIcon) linearLayout2.findViewById(R.id._name_removed__res_0x7f0b168b);
            kdg.A0D = num;
            kdg.A00 = 1;
            kdg.A09 = c6hv2;
            kdg.A08 = c6hzA06;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c42026Ju5.A0J = kdg;
            EditorToolsIcon editorToolsIcon7 = kdg.A0A;
            FbUserSession fbUserSession4 = kdg.A03;
            editorToolsIcon7.setOnClickListener(new ViewOnClickListenerC42220Jzd(fbUserSession4, kdg));
            EditorToolsIcon editorToolsIcon8 = kdg.A0B;
            editorToolsIcon8.setOnClickListener(new ViewOnClickListenerC42221Jze(fbUserSession4, kdg));
            editorToolsIcon7.A0K(fbUserSession4);
            editorToolsIcon8.A0K(fbUserSession4);
            EditorToolsIcon editorToolsIcon9 = kdg.A0C;
            if (editorToolsIcon9 != null) {
                editorToolsIcon9.setOnClickListener(new ViewOnClickListenerC42222Jzf(kdg));
                editorToolsIcon9.A0K(fbUserSession4);
            }
            ((C470925g) kdg.A06.get()).A00 = new KE6(fbUserSession4, kdg);
            KDG.A01(fbUserSession4, kdg);
            KDG.A00(fbUserSession4, kdg);
            C4MP c4mpA0t2 = AbstractC36435HSq.A0t(c42026Ju5.A06);
            C40632JMa c40632JMa = new C40632JMa(c42026Ju5);
            AbstractC272018e.A0F(c4mpA0t2);
            KDE kde = new KDE();
            kde.A03 = C271918d.A00(68318);
            C271818c c271818cA002 = C271818c.A00(16710);
            kde.A02 = fbUserSession2;
            kde.A00 = context;
            kde.A04 = c40632JMa;
            kde.A01 = resources;
            EditorToolsIcon editorToolsIconA0016 = A00(linearLayout2, R.id._name_removed__res_0x7f0b04a2);
            kde.A07 = editorToolsIconA0016;
            AbstractC36436HSr.A1K(enumC34131dQ2, (C45761zk) c271818cA002.get(), editorToolsIconA0016);
            EditorToolsIcon editorToolsIconA0017 = A00(linearLayout2, R.id._name_removed__res_0x7f0b049d);
            kde.A05 = editorToolsIconA0017;
            AbstractC36436HSr.A1K(EnumC34131dQ.A7K, (C45761zk) c271818cA002.get(), editorToolsIconA0017);
            EditorToolsIcon editorToolsIconA0018 = A00(linearLayout2, R.id._name_removed__res_0x7f0b049e);
            kde.A06 = editorToolsIconA0018;
            AbstractC36436HSr.A1K(EnumC34131dQ.A2G, (C45761zk) c271818cA002.get(), editorToolsIconA0018);
            EditorToolsIcon editorToolsIconA0019 = A00(linearLayout2, R.id._name_removed__res_0x7f0b04a4);
            kde.A08 = editorToolsIconA0019;
            AbstractC36436HSr.A1K(EnumC34131dQ.A6V, (C45761zk) c271818cA002.get(), editorToolsIconA0019);
            EditorToolsIcon editorToolsIconA0020 = A00(linearLayout2, R.id._name_removed__res_0x7f0b04a7);
            kde.A0A = editorToolsIconA0020;
            AbstractC36436HSr.A1K(EnumC34131dQ.A7Q, (C45761zk) c271818cA002.get(), editorToolsIconA0020);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c42026Ju5.A0H = kde;
            ViewOnClickListenerC42209JzS viewOnClickListenerC42209JzS = new ViewOnClickListenerC42209JzS(kde);
            EditorToolsIcon editorToolsIcon10 = kde.A07;
            editorToolsIcon10.setOnClickListener(viewOnClickListenerC42209JzS);
            EditorToolsIcon editorToolsIcon11 = kde.A05;
            editorToolsIcon11.setOnClickListener(viewOnClickListenerC42209JzS);
            EditorToolsIcon editorToolsIcon12 = kde.A06;
            editorToolsIcon12.setOnClickListener(viewOnClickListenerC42209JzS);
            EditorToolsIcon editorToolsIcon13 = kde.A08;
            editorToolsIcon13.setOnClickListener(viewOnClickListenerC42209JzS);
            EditorToolsIcon editorToolsIcon14 = kde.A0A;
            editorToolsIcon14.setOnClickListener(viewOnClickListenerC42209JzS);
            editorToolsIcon10.A0K(fbUserSession2);
            editorToolsIcon11.A0K(fbUserSession2);
            editorToolsIcon12.A0K(fbUserSession2);
            editorToolsIcon13.A0K(fbUserSession2);
            editorToolsIcon14.A0K(fbUserSession2);
            editorToolsIcon10.A0J(-1);
            editorToolsIcon11.A0J(-1);
            editorToolsIcon12.A0J(-1);
            editorToolsIcon13.A0J(-1);
            editorToolsIcon14.A0J(-1);
            ((C470925g) kde.A03.get()).A00 = new KE4(fbUserSession2, kde);
            c42026Ju5.A08.get();
            C24750yX.A0G(fbUserSession2, 1);
            KDD kdd = new KDD();
            kdd.A01 = fbUserSession2;
            kdd.A02 = C273518x.A00(83182);
            C24750yX.A0C(context);
            kdd.A03 = C273318u.A01(context, 68318);
            C24750yX.A0C(resources);
            kdd.A00 = resources;
            C273418w.A0G(kdd.A02);
            ((C470925g) C273418w.A0D(kdd.A03)).A00 = new KE3(kdd);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42026Ju5.A0K = kdd;
            ((C470925g) c42026Ju5.A0E.get()).A00 = new KE1(c42026Ju5);
            viewGroup.setClickable(false);
            return linearLayout;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.AbstractC41979JtA
    public void A09() {
        super.A09();
        C42026Ju5 c42026Ju5 = this.A04;
        if (c42026Ju5 != null) {
            C4GG it = c42026Ju5.A0e.iterator();
            while (it.hasNext()) {
                ((EditorToolsIcon) it.next()).A0F();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:397:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0011 A[SYNTHETIC] */
    @Override // p000X.AbstractC41979JtA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0C() {
        JMZ jmz;
        C6HV c6hv;
        ImmutableSet immutableSet;
        EnumC84593wU enumC84593wU;
        boolean zA08;
        boolean zA04;
        super.A0C();
        C42026Ju5 c42026Ju5 = this.A04;
        if (c42026Ju5 != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG it = c42026Ju5.A0e.iterator();
            while (it.hasNext()) {
                EditorToolsIcon editorToolsIcon = (EditorToolsIcon) it.next();
                FbUserSession fbUserSession = c42026Ju5.A04;
                EnumC39851Ivw enumC39851Ivw = c42026Ju5.A0d;
                if (enumC39851Ivw == EnumC39851Ivw.A0I) {
                    if (editorToolsIcon == c42026Ju5.A0Q) {
                        if (!(!((AbstractC41979JtA) c42026Ju5.A0F.A00).A05.A00.A11.A0U().isEmpty()) && (c6hv = c42026Ju5.A0L) != C6HV.A0h && !C6HW.A07(c6hv)) {
                            c42026Ju5.A0B.get();
                        }
                    } else if (editorToolsIcon == c42026Ju5.A0V) {
                        C6HV c6hv2 = c42026Ju5.A0L;
                        C24750yX.A0G(c6hv2, 0);
                        if (c6hv2 != C6HV.A0h && !C42026Ju5.A06(c42026Ju5)) {
                            IZP izp = c42026Ju5.A0F.A00;
                            if (((AbstractC41979JtA) izp).A05.A02.A0Q.A0S != C0RG.A01) {
                                zA08 = izp.A0O();
                                if (!zA08) {
                                    builder.add((Object) editorToolsIcon);
                                }
                            } else {
                                builder.add((Object) editorToolsIcon);
                            }
                        }
                    } else if (editorToolsIcon == c42026Ju5.A0c) {
                        if (!C42026Ju5.A06(c42026Ju5) && C42026Ju5.A05(c42026Ju5)) {
                            C24750yX.A0G(c42026Ju5.A0L, 0);
                            if (!C6HW.A07(r0)) {
                                immutableSet = c42026Ju5.A0g;
                                enumC84593wU = EnumC84593wU.A0T;
                                zA04 = immutableSet.contains(enumC84593wU);
                                if (zA04) {
                                }
                            }
                        }
                    } else if (editorToolsIcon == c42026Ju5.A0S) {
                        if (!C42026Ju5.A06(c42026Ju5)) {
                            boolean zEquals = C6HZ.A06.equals(c42026Ju5.A0F.A00.A06());
                            zA08 = C6HV.A00.A08(c42026Ju5.A0L);
                            if (zEquals) {
                                if (!zA08) {
                                }
                            }
                        }
                    } else if (editorToolsIcon == c42026Ju5.A0M || editorToolsIcon == c42026Ju5.A0N) {
                        if (!C42026Ju5.A06(c42026Ju5) && ((AbstractC41979JtA) c42026Ju5.A0F.A00).A05.A02.A0Q.A0S == C0RG.A01) {
                            builder.add((Object) editorToolsIcon);
                        }
                    } else if (editorToolsIcon == c42026Ju5.A0U) {
                        if (!C42026Ju5.A06(c42026Ju5)) {
                            if (C42026Ju5.A05(c42026Ju5)) {
                                immutableSet = c42026Ju5.A0g;
                                enumC84593wU = EnumC84593wU.A0X;
                                zA04 = immutableSet.contains(enumC84593wU);
                                if (zA04) {
                                }
                            } else {
                                builder.add((Object) editorToolsIcon);
                            }
                        }
                    } else if (editorToolsIcon == c42026Ju5.A0O || editorToolsIcon == c42026Ju5.A0P) {
                        if (!C42026Ju5.A06(c42026Ju5)) {
                            if (C42026Ju5.A05(c42026Ju5)) {
                                immutableSet = c42026Ju5.A0g;
                                enumC84593wU = EnumC84593wU.A0U;
                                zA04 = immutableSet.contains(enumC84593wU);
                                if (zA04) {
                                }
                            } else {
                                builder.add((Object) editorToolsIcon);
                            }
                        }
                    } else if (editorToolsIcon == c42026Ju5.A0T) {
                        if (!C42026Ju5.A06(c42026Ju5)) {
                            if (C42026Ju5.A05(c42026Ju5)) {
                                immutableSet = c42026Ju5.A0g;
                                enumC84593wU = EnumC84593wU.A0W;
                                zA04 = immutableSet.contains(enumC84593wU);
                                if (zA04) {
                                }
                            } else {
                                builder.add((Object) editorToolsIcon);
                            }
                        }
                    } else if (editorToolsIcon == c42026Ju5.A0Z) {
                        if (C6HW.A03(c42026Ju5.A0L) && !C42026Ju5.A06(c42026Ju5)) {
                            c42026Ju5.A0C.get();
                            zA08 = C18N.A1X(C1CO.A0B(fbUserSession, 0), 36323204142223368L);
                            if (!zA08) {
                            }
                        }
                    } else if (editorToolsIcon == c42026Ju5.A0X) {
                        C6HV c6hv3 = c42026Ju5.A0L;
                        if (!C42026Ju5.A06(c42026Ju5)) {
                            c42026Ju5.A09.get();
                            C24750yX.A0G(c42026Ju5.A04, 0);
                            C24750yX.A0G(c6hv3, 1);
                            D21.A00.contains(c6hv3);
                        }
                    } else {
                        if (editorToolsIcon == c42026Ju5.A0b) {
                            zA08 = C42026Ju5.A07(c42026Ju5);
                        } else if (editorToolsIcon == c42026Ju5.A0a) {
                            C6HV c6hv4 = c42026Ju5.A0L;
                            if (!C42026Ju5.A06(c42026Ju5) && C18N.A1X(AbstractC36438HSt.A0l(c42026Ju5.A0B), 2342157112320598121L)) {
                                zA04 = C6HW.A04(c6hv4);
                                if (zA04) {
                                }
                            }
                        } else if (editorToolsIcon == c42026Ju5.A0R) {
                            zA08 = C42026Ju5.A08(c42026Ju5, c42026Ju5.A0L);
                        } else if (editorToolsIcon == c42026Ju5.A0W) {
                            C6HV c6hv5 = c42026Ju5.A0L;
                            zA08 = false;
                            if (!C42026Ju5.A06(c42026Ju5)) {
                                IZP izp2 = c42026Ju5.A0F.A00;
                                ThreadKey threadKey = izp2.A05.A01.A0B.A05;
                                if (((AbstractC41979JtA) izp2).A05.A02.A0Q.A0S == C0RG.A01 && AbstractC36435HSq.A0v(c42026Ju5.A0B).A09(c42026Ju5.A04, threadKey, c6hv5)) {
                                    zA08 = true;
                                }
                            }
                            if (AbstractC36437HSs.A1b(zA08) && c42026Ju5.A0W.getVisibility() != 0) {
                                C2J8 c2j8 = (C2J8) c42026Ju5.A05.get();
                                ThreadKey threadKey2 = c42026Ju5.A0F.A00.A05.A01.A0B.A05;
                                C24750yX.A0G(fbUserSession, 0);
                                C2J8.A0J(C2J9.A00(threadKey2), c2j8, AbstractC165647oU.A0W(threadKey2), "imagine_v2_edit_button");
                            }
                        } else {
                            builder.add((Object) editorToolsIcon);
                        }
                        if (!zA08) {
                        }
                    }
                    if (editorToolsIcon.getVisibility() == 0) {
                    }
                } else if (editorToolsIcon == C42026Ju5.A01(c42026Ju5, enumC39851Ivw)) {
                    zA04 = C42026Ju5.A04(fbUserSession, c42026Ju5);
                    if (zA04) {
                        builder.add((Object) editorToolsIcon);
                    } else if (editorToolsIcon.getVisibility() == 0) {
                        editorToolsIcon.A0F();
                    }
                } else if (editorToolsIcon.getVisibility() == 0) {
                }
            }
            FbUserSession fbUserSession2 = c42026Ju5.A04;
            ImmutableList immutableListBuild = builder.build();
            if (c42026Ju5.A0d == EnumC39851Ivw.A0I && C42026Ju5.A04(fbUserSession2, c42026Ju5) && immutableListBuild.size() > 5) {
                ImmutableList.Builder builder2 = ImmutableList.builder();
                builder2.addAll(immutableListBuild.subList(0, 4));
                EditorToolsIcon editorToolsIcon2 = c42026Ju5.A0Y;
                Preconditions.checkNotNull(editorToolsIcon2);
                builder2.add((Object) editorToolsIcon2);
                c42026Ju5.A0f = immutableListBuild.subList(4, immutableListBuild.size());
                immutableListBuild = builder2.build();
            } else {
                c42026Ju5.A0f = null;
                EditorToolsIcon editorToolsIcon3 = c42026Ju5.A0Y;
                if (editorToolsIcon3 != null && editorToolsIcon3.getVisibility() == 0) {
                    editorToolsIcon3.A0F();
                }
            }
            C4GG it2 = immutableListBuild.iterator();
            while (it2.hasNext()) {
                EditorToolsIcon editorToolsIcon4 = (EditorToolsIcon) it2.next();
                boolean z = false;
                if (c42026Ju5.A0d == EnumC39851Ivw.A0C || ((jmz = c42026Ju5.A0F) != null && jmz.A00.A06() == C6HZ.A02 && jmz.A00.A0O())) {
                    editorToolsIcon4.A02.A03();
                    editorToolsIcon4.setVisibility(0);
                } else {
                    z = true;
                    editorToolsIcon4.A0G();
                }
                if (c42026Ju5.A0h != C0RG.A0C && AbstractC36435HSq.A0I(c42026Ju5.A02) != 2) {
                    if (z) {
                        editorToolsIcon4.A0H();
                    } else if (editorToolsIcon4.A07) {
                        editorToolsIcon4.A03.A03();
                    }
                }
            }
            ImmutableList immutableList = c42026Ju5.A0f;
            if (immutableList != null) {
                C4GG it3 = immutableList.iterator();
                while (it3.hasNext()) {
                    EditorToolsIcon editorToolsIcon5 = (EditorToolsIcon) it3.next();
                    if (editorToolsIcon5.getVisibility() == 0) {
                        editorToolsIcon5.A0F();
                    }
                }
            }
            if (c42026Ju5.A0h == C0RG.A00) {
                ((C470925g) c42026Ju5.A0E.get()).A01("main_icon_text_timeout_tag", 2500L);
                c42026Ju5.A0h = C0RG.A01;
            }
        }
    }

    @Override // p000X.AbstractC41979JtA
    public void A0D(FbUserSession fbUserSession, C6HZ c6hz, JZM jzm) {
        super.A0D(fbUserSession, c6hz, jzm);
        C42026Ju5 c42026Ju5 = this.A04;
        if (c42026Ju5 != null) {
            c42026Ju5.A09();
        }
    }
}
