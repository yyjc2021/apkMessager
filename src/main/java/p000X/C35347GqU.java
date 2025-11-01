package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.GqU */
/* loaded from: classes7.dex */
public final class C35347GqU implements HNZ {
    public static final InterfaceC36382HQh A0M = new C30243EEq(3);
    public static final InterfaceC36382HQh A0N = new C30243EEq(4);
    public C34436GRv A00;
    public HashMap A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C30245EEt A07;
    public final C44811xz A08;
    public final FN5 A09;
    public final C2B8 A0A;
    public final C33890Fxf A0B;
    public final HRI A0C;
    public final C30461EOj A0D;
    public final C30417EMf A0E;
    public final Boolean A0F;
    public final Integer A0G;
    public final HashMap A0H;
    public final boolean A0I;
    public final LiveData A0J;
    public final C0M4 A0K;
    public final InterfaceC12750aj A0L;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C35347GqU(Context context, LiveData liveData, FbUserSession fbUserSession, C44811xz c44811xz, FN5 fn5, C2B8 c2b8, C33890Fxf c33890Fxf, HRI hri, C30461EOj c30461EOj, Integer num, HashMap map) {
        boolean z;
        EGU eguA00 = EGU.A00(this, 19);
        this.A0L = eguA00;
        this.A0H = AnonymousClass001.A0w();
        this.A00 = (C34436GRv) AbstractC272018e.A05(98699);
        this.A0J = liveData;
        this.A0D = c30461EOj;
        AbstractC272018e.A07(context, 164116);
        this.A09 = fn5;
        this.A0C = hri;
        this.A0B = c33890Fxf;
        this.A08 = c44811xz;
        this.A0E = new C30417EMf(fbUserSession, context);
        if (fn5 == FN5.A0E) {
            z = c33890Fxf != null;
        }
        this.A0I = z;
        this.A0F = AbstractC22353AkE.A0q(AnonymousClass001.A1U(eguA00.get()));
        this.A0A = c2b8;
        this.A0G = num;
        this.A01 = map;
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A04 = C271918d.A00(69401);
        this.A05 = C271818c.A00(65574);
        this.A0K = C271818c.A00(99233);
        AbstractC272018e.A07(context, 98602);
        this.A07 = new C30245EEt(fbUserSession, context);
        this.A06 = C271818c.A00(66086);
    }

    public static InterfaceC163557ke A00(InterfaceC36423HSd interfaceC36423HSd, G3Q g3q, C35347GqU c35347GqU) {
        c35347GqU.A06.get();
        String str = C18N.A1X(C1CO.A05(c35347GqU.A03), 72343123463841356L) ? "" : g3q.A03;
        EMK emkA00 = EMK.A00(c35347GqU.A0E, str);
        String str2 = g3q.A02;
        emkA00.A05 = str2;
        emkA00.A06 = AbstractC10760Rg.A0k(str2, " ", str);
        emkA00.A02 = AbstractC29281Ij.A0A(str2) ? null : new ViewOnClickListenerC34484GaH(c35347GqU, g3q, interfaceC36423HSd, str, 3);
        return emkA00.A01();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC163557ke A01(C35347GqU c35347GqU, Integer num) {
        LiveData liveData;
        AnonymousClass599 anonymousClass599;
        Context context = c35347GqU.A02;
        AbstractC30254EFd abstractC30254EFdA01 = ((EFW) AbstractC272018e.A07(context, 101105)).A01(context, new ViewOnClickListenerC34508Gag(c35347GqU, num, 50), AbstractC93754aD.A0Y(context), C0RG.A00);
        boolean zA0V = C24750yX.A0V(num, context);
        Integer num2 = C0RG.A01;
        String strA0v = AbstractC22353AkE.A0v(context, num == num2 ? 2132033843 : 2132034877);
        String strA0v2 = AbstractC22353AkE.A0v(context, num == num2 ? 2132033842 : 2132034876);
        C24750yX.A0G(strA0v2, zA0V ? 1 : 0);
        C0DK c0dkA0H = AbstractC165637oT.A0H(context);
        AbstractC165617oR.A15(c0dkA0H, strA0v2, abstractC30254EFdA01, 33);
        SpannableString spannableStringA00 = c0dkA0H.A00();
        c35347GqU.A06.get();
        boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(c35347GqU.A03, 0), 72341615930645811L);
        if (num != num2) {
            liveData = null;
        } else {
            if (zA1X) {
                C0DK c0dkA0H2 = AbstractC165637oT.A0H(context);
                c0dkA0H2.A03(context.getString(2132033844));
                c0dkA0H2.A06(abstractC30254EFdA01, "restore-now", strA0v2, 33);
                SpannableString spannableStringA002 = c0dkA0H2.A00();
                LiveData liveData2 = c35347GqU.A0J;
                C59B c59b = new C59B();
                c59b.A01 = spannableStringA002;
                c59b.A00 = liveData2;
                anonymousClass599 = c59b;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return anonymousClass599;
            }
            liveData = c35347GqU.A0J;
        }
        C24750yX.A0G(strA0v, 0);
        AnonymousClass599 anonymousClass5992 = new AnonymousClass599();
        anonymousClass5992.A02 = strA0v;
        anonymousClass5992.A01 = spannableStringA00;
        anonymousClass5992.A00 = liveData;
        anonymousClass599 = anonymousClass5992;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return anonymousClass599;
    }

    private ImmutableList A02(InterfaceC36423HSd interfaceC36423HSd, EMU emu, ImmutableList immutableList, int i) {
        if (immutableList.isEmpty()) {
            return ImmutableList.m410of();
        }
        C35388GrC c35388GrC = new C35388GrC(interfaceC36423HSd, this, emu, i);
        int size = (immutableList.size() / 3) + 1;
        ImmutableList.Builder builder = ImmutableList.builder();
        int i2 = 0;
        while (i2 < size) {
            C30417EMf c30417EMf = this.A0E;
            int i3 = i2 * 3;
            i2++;
            ImmutableList immutableListSubList = immutableList.subList(i3, Math.min(i2 * 3, immutableList.size()));
            C18P.A1I(interfaceC36423HSd, immutableListSubList);
            long jHashCode = immutableListSubList.hashCode() + 31;
            ImmutableList immutableListA00 = C30417EMf.A00(interfaceC36423HSd, c30417EMf, c35388GrC, immutableListSubList, 3);
            C59I c59i = new C59I();
            c59i.A01 = jHashCode;
            c59i.A03 = immutableListA00;
            c59i.A02 = null;
            c59i.A00 = immutableListA00.size();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c59i);
        }
        return builder.build();
    }

    public static void A03(C30246EEu c30246EEu, C35347GqU c35347GqU, C1083656w c1083656w) throws Resources.NotFoundException {
        Context context = c35347GqU.A02;
        MigColorScheme migColorSchemeA0V = ECH.A0V(context);
        String string = context.getResources().getString(2132020102);
        C24750yX.A0G(migColorSchemeA0V, 0);
        C9YR c9yr = C9YR.A03;
        GwI gwI = new GwI(c30246EEu, c35347GqU);
        C5BR c5br = new C5BR();
        c5br.A04 = true;
        c5br.A01 = c9yr;
        c5br.A03 = string;
        c5br.A02 = migColorSchemeA0V;
        c5br.A00 = gwI;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22355AkG.A1S(c1083656w, c5br);
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0118 A[PHI: r36
      0x0118: PHI (r36v3 boolean) = (r36v0 boolean), (r36v4 boolean) binds: [B:155:0x0116, B:153:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0156 A[PHI: r36
      0x0156: PHI (r36v1 boolean) = (r36v0 boolean), (r36v3 boolean) binds: [B:155:0x0116, B:157:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.HNZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList DFf(G65 g65, ImmutableList immutableList) {
        ImmutableList immutableListA02;
        EMU emu = new EMU();
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList.Builder builder2 = ImmutableList.builder();
        FN9 fn9 = null;
        List list = g65 != null ? g65.A08 : null;
        C4GG it = immutableList.iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (it.hasNext()) {
            EEv eEv = (EEv) it.next();
            Boolean bool = Boolean.TRUE;
            InterfaceC36382HQh interfaceC36382HQh = A0M;
            if (bool.equals(eEv.A03(interfaceC36382HQh))) {
                i = -1;
            }
            InterfaceC36423HSd interfaceC36423HSd = eEv.A00;
            FN9 fn9A00 = EG7.A00(interfaceC36423HSd);
            AnonymousClass001.A1E(fn9A00, this.A0H, i3);
            if (fn9A00 == FN9.A0N || fn9A00 == FN9.A0C) {
                builder2.add((Object) eEv);
            } else {
                final C22541AnL c22541AnL = new C22541AnL(eEv);
                c22541AnL.A00 = i2;
                c22541AnL.A01 = i3;
                c22541AnL.A07 = list;
                final C33892Fxh c33892Fxh = new C33892Fxh();
                if (fn9A00 != FN9.A0R) {
                    boolean z = fn9A00 == FN9.A0S;
                    InterfaceC163557ke interfaceC163557ke = (InterfaceC163557ke) eEv.A03(new C35397GrM(eEv, new GrR(g65, eEv, c33892Fxh, this, emu, i2, i4, i, i3, z), this));
                    if (interfaceC163557ke != null) {
                        C5EG c5eg = new C5EG(interfaceC163557ke, this.A07, new HMZ() { // from class: X.EFV
                            @Override // p000X.HMZ
                            public final EFU Asf() {
                                C22541AnL c22541AnL2 = c22541AnL;
                                c22541AnL2.A05 = (String) c33892Fxh.A00;
                                return c22541AnL2.A00();
                            }
                        });
                        AnonymousClass575 anonymousClass575 = new AnonymousClass575(interfaceC163557ke, c5eg);
                        C5E8 c5e8A00 = C5E8.A01.A00(this.A03, this.A08, c5eg);
                        if (c5e8A00 != null) {
                            anonymousClass575 = new AnonymousClass575(anonymousClass575, c5e8A00);
                        }
                        AnonymousClass575 anonymousClass5752 = anonymousClass575;
                        if (i2 == 0 && bool.equals(eEv.A03(A0N))) {
                            i2 = 0;
                        } else {
                            i2++;
                            if (!bool.equals(eEv.A03(interfaceC36382HQh)) && EMB.A00(interfaceC36423HSd) && !C1070551c.A02((C51b) eEv.A03(EEv.A07))) {
                                i4++;
                            }
                            i++;
                        }
                        if (((EME) this.A0K.get()).A00()) {
                            String str = (String) eEv.A03(C30249EEy.A00);
                            Number number = (Number) eEv.A03(C35396GrK.A00);
                            Capabilities capabilities = (Capabilities) eEv.A03(GrL.A00);
                            C51b c51b = (C51b) eEv.A03(EEv.A07);
                            Object objA03 = eEv.A03(EF1.A00);
                            Preconditions.checkNotNull(objA03);
                            DataSourceIdentifier dataSourceIdentifier = (DataSourceIdentifier) objA03;
                            C2B8 c2b8 = C2B8.A0S;
                            Double dValueOf = Double.valueOf(number == null ? 0.0d : number.floatValue());
                            if (capabilities != null) {
                                boolean z2 = true;
                                if (!capabilities.A00(76)) {
                                    z2 = false;
                                    if (capabilities != null) {
                                        boolean z3 = capabilities.A00(83);
                                        anonymousClass575 = new AnonymousClass575(anonymousClass5752, new C5E6(dataSourceIdentifier, c51b, interfaceC36423HSd, c2b8, Boolean.valueOf(z3), dValueOf, str, z2));
                                    }
                                }
                            }
                        }
                        builder.add((Object) anonymousClass575);
                        if (fn9 != null) {
                            if (fn9A00 != fn9 && EMB.A00(interfaceC36423HSd) && !C1070551c.A02((C51b) eEv.A03(EEv.A07))) {
                                i3++;
                            }
                        }
                        fn9 = fn9A00;
                    }
                }
            }
        }
        ImmutableList immutableListBuild = builder2.build();
        if (!immutableListBuild.isEmpty()) {
            if (immutableListBuild.isEmpty()) {
                immutableListA02 = ImmutableList.m410of();
            } else {
                C35393GrH c35393GrH = new C35393GrH(this, 2);
                C35393GrH c35393GrH2 = new C35393GrH(this, 3);
                ImmutableList.Builder builder3 = ImmutableList.builder();
                ImmutableList.Builder builder4 = ImmutableList.builder();
                InterfaceC36423HSd interfaceC36423HSd2 = ((EEv) C18N.A0p(immutableListBuild)).A00;
                C4GG it2 = immutableListBuild.iterator();
                while (it2.hasNext()) {
                    EEv eEv2 = (EEv) it2.next();
                    if (Boolean.TRUE.equals(eEv2.A03(A0M))) {
                        builder4.addAll(A02(interfaceC36423HSd2, emu, builder3.build(), i3));
                        builder3 = ImmutableList.builder();
                        if (eEv2.A03(c35393GrH) != null) {
                            builder4.add(eEv2.A03(c35393GrH));
                        }
                    } else {
                        Object objA032 = eEv2.A03(c35393GrH2);
                        if (objA032 != null) {
                            builder3.add(objA032);
                        }
                    }
                }
                immutableListA02 = C1C4.A02(builder4, A02(interfaceC36423HSd2, emu, builder3.build(), i3));
            }
            builder.addAll(immutableListA02);
        }
        ImmutableList immutableListBuild2 = builder.build();
        int size = immutableListBuild2.size();
        if (emu.A00 != -1) {
            throw AnonymousClass001.A0L("mNumTotalItems was already set!");
        }
        emu.A00 = size;
        return immutableListBuild2;
    }
}
