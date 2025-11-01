package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EMP implements HNZ {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C30245EEt A03;
    public C44811xz A04;
    public C44811xz A05;
    public FN5 A06;
    public C2B8 A07;
    public C41321rL A08;
    public HRI A09;
    public C30417EMf A0A;
    public EME A0B;
    public HT1 A0C;
    public WeakReference A0D;
    public HashMap A0E;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private InterfaceC163557ke A00(Integer num) throws Resources.NotFoundException {
        String string;
        FN5 fn5;
        AbstractC33322Fnc abstractC33322Fnc = AbstractC33322Fnc.$redex_init_class;
        int iIntValue = num.intValue();
        String string2 = "";
        if (iIntValue == 1) {
            string = this.A0C.getString(2132029687);
            fn5 = FN5.A0W;
        } else if (iIntValue == 3) {
            string = this.A0C.getString(2132029684);
            fn5 = FN5.A0L;
        } else {
            if (iIntValue != 2) {
                fn5 = FN5.A0P;
                string = "";
                if (fn5 != FN5.A0P) {
                    string2 = this.A0C.getString(2132029692);
                }
                ViewOnClickListenerC34482GaE viewOnClickListenerC34482GaE = new ViewOnClickListenerC34482GaE(this, fn5, string, 3);
                EMK emkA00 = EMK.A00(this.A0A, string);
                emkA00.A05 = string2;
                emkA00.A02 = viewOnClickListenerC34482GaE;
                return emkA00.A01();
            }
            string = this.A0C.getString(2132029682);
            fn5 = FN5.A0G;
        }
        if (string != null) {
            if (fn5 != FN5.A0P) {
            }
        }
        ViewOnClickListenerC34482GaE viewOnClickListenerC34482GaE2 = new ViewOnClickListenerC34482GaE(this, fn5, string, 3);
        EMK emkA002 = EMK.A00(this.A0A, string);
        emkA002.A05 = string2;
        emkA002.A02 = viewOnClickListenerC34482GaE2;
        return emkA002.A01();
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d2 A[PHI: r20
      0x00d2: PHI (r20v5 boolean) = (r20v2 boolean), (r20v6 boolean) binds: [B:65:0x00d0, B:63:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0101 A[PHI: r20
      0x0101: PHI (r20v3 boolean) = (r20v2 boolean), (r20v5 boolean) binds: [B:65:0x00d0, B:67:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ImmutableList A01(EL0 el0, EMU emu, ImmutableList immutableList, int i) {
        if (immutableList.isEmpty()) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            C30246EEu c30246EEu = (C30246EEu) it.next();
            int i3 = this.A00;
            InterfaceC163557ke interfaceC163557ke = (InterfaceC163557ke) c30246EEu.A08(new EMQ(el0, c30246EEu, this, emu, i2, i3, i2, i));
            if (interfaceC163557ke != null) {
                EEv eEvA01 = EEv.A01(el0, c30246EEu);
                C44811xz c44811xz = this.A04;
                C24750yX.A0G(eEvA01, 0);
                C5EG c5eg = new C5EG(interfaceC163557ke, this.A03, new ELQ(new EFU(null, eEvA01, null, null, null, null, null, i3, i2, true), 1));
                AnonymousClass575 anonymousClass575 = new AnonymousClass575(interfaceC163557ke, c5eg);
                C5E8 c5e8A00 = C5E8.A01.A00(this.A02, c44811xz, c5eg);
                if (c5e8A00 != null) {
                    anonymousClass575 = new AnonymousClass575(anonymousClass575, c5e8A00);
                }
                AnonymousClass575 anonymousClass5752 = anonymousClass575;
                if (this.A0B.A00()) {
                    RankingLoggingItem rankingLoggingItem = (RankingLoggingItem) eEvA01.A03(EF3.A00);
                    String str = (String) eEvA01.A03(C30249EEy.A00);
                    Capabilities capabilities = (Capabilities) eEvA01.A03(GrL.A00);
                    C51b c51b = (C51b) eEvA01.A03(EEv.A07);
                    Object objA03 = eEvA01.A03(EF1.A00);
                    Preconditions.checkNotNull(objA03);
                    DataSourceIdentifier dataSourceIdentifier = (DataSourceIdentifier) objA03;
                    InterfaceC36423HSd interfaceC36423HSd = eEvA01.A00;
                    C2B8 c2b8 = C2B8.A0S;
                    Double dValueOf = Double.valueOf(rankingLoggingItem == null ? 0.0d : rankingLoggingItem.A00);
                    if (capabilities != null) {
                        boolean z = true;
                        if (!capabilities.A00(76)) {
                            z = false;
                            if (capabilities != null) {
                                boolean z2 = capabilities.A00(83);
                                anonymousClass575 = new AnonymousClass575(anonymousClass5752, new C5E6(dataSourceIdentifier, c51b, interfaceC36423HSd, c2b8, Boolean.valueOf(z2), dValueOf, str, z));
                            }
                        }
                    }
                }
                i2++;
                if (EMB.A00(el0)) {
                    this.A00++;
                }
                builder.add((Object) anonymousClass575);
            }
        }
        return builder.build();
    }

    private ImmutableList A02(EMU emu, ImmutableList immutableList) throws Resources.NotFoundException {
        if (immutableList.isEmpty() || immutableList.size() < C18N.A08(AbstractC93734aB.A0o(this.A02, 0), 72624783125448407L)) {
            return ImmutableList.m410of();
        }
        C30418EMg c30418EMg = new C30418EMg(this, emu, 0);
        EL0 el0 = EL0.A0i;
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) EMK.A00(this.A0A, this.A0C.getString(2132029691)).A01());
        ImmutableList immutableListSubList = immutableList.subList(0, Math.min(immutableList.size(), C18N.A08(C1CO.A03(), 72624783125513944L)));
        C30417EMf c30417EMf = this.A0A;
        C44811xz c44811xz = this.A05;
        C24750yX.A0G(immutableListSubList, 2);
        long jHashCode = immutableListSubList.hashCode() + 31;
        ImmutableList immutableListA00 = C30417EMf.A00(el0, c30417EMf, c30418EMg, immutableListSubList, 2);
        C59O c59o = new C59O();
        c59o.A01 = jHashCode;
        c59o.A03 = immutableListA00;
        c59o.A02 = c44811xz;
        c59o.A00 = immutableListA00.size();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ECF.A14(builder, c59o);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:139:0x003f A[PHI: r4
      0x003f: PHI (r4v2 X.EL0) = 
      (r4v0 X.EL0)
      (r4v0 X.EL0)
      (r4v0 X.EL0)
      (r4v0 X.EL0)
      (r4v0 X.EL0)
      (r4v0 X.EL0)
      (r4v0 X.EL0)
      (r4v0 X.EL0)
      (r4v0 X.EL0)
      (r4v0 X.EL0)
      (r4v0 X.EL0)
      (r4v0 X.EL0)
      (r4v0 X.EL0)
      (r4v0 X.EL0)
      (r4v3 X.EL0)
     binds: [B:147:0x005d, B:227:0x0384, B:215:0x02ff, B:211:0x02cb, B:204:0x02a9, B:201:0x0274, B:193:0x0230, B:195:0x0249, B:196:0x024b, B:198:0x0251, B:187:0x01e9, B:172:0x013a, B:160:0x00f6, B:150:0x0065, B:138:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0384  */
    @Override // p000X.HNZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList DFf(G65 g65, ImmutableList immutableList) throws Resources.NotFoundException {
        EL0 el0;
        ImmutableList.Builder builder;
        Object objA01;
        ImmutableList immutableListA02;
        ImmutableList.Builder builder2;
        EMK emkA00;
        ViewOnClickListenerC22733Aqf viewOnClickListenerC22733Aqf;
        ImmutableList immutableListA01;
        EnumC34131dQ enumC34131dQ;
        if (immutableList != null && immutableList.isEmpty()) {
            return ImmutableList.m410of();
        }
        int i = 0;
        this.A00 = 0;
        EMU emu = new EMU();
        ImmutableList.Builder builder3 = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            G4C g4c = (G4C) it.next();
            FbUserSession fbUserSession = this.A02;
            ImmutableList immutableListSubList = g4c.A01;
            if (!immutableListSubList.isEmpty() || (el0 = g4c.A00) == EL0.A0W || el0 == EL0.A0e) {
                AbstractC33322Fnc abstractC33322Fnc = AbstractC33322Fnc.$redex_init_class;
                el0 = g4c.A00;
                int iOrdinal = el0.ordinal();
                switch (iOrdinal) {
                    case 1:
                    case 2:
                        if (!immutableListSubList.isEmpty()) {
                            Integer num = g4c.A02;
                            int iIntValue = num != null ? num.intValue() : immutableListSubList.size();
                            if (g4c.A04 && immutableListSubList.size() > iIntValue) {
                                immutableListSubList = immutableListSubList.subList(0, iIntValue);
                            }
                            builder2 = ImmutableList.builder();
                            builder2.add((Object) EMK.A00(this.A0A, this.A0C.getString(2132029693)).A01());
                            immutableListA01 = A01(EL0.A0l, emu, immutableListSubList, i);
                            builder2.addAll(immutableListA01);
                            immutableListA02 = builder2.build();
                            break;
                        }
                        immutableListA02 = ImmutableList.m410of();
                        break;
                    case 3:
                    case 4:
                    case 8:
                    case 11:
                    default:
                        immutableListA02 = ImmutableList.m410of();
                        break;
                    case 5:
                        if (!immutableListSubList.isEmpty()) {
                            C30418EMg c30418EMg = new C30418EMg(this, emu, 2);
                            builder = ImmutableList.builder();
                            HT1 ht1 = this.A0C;
                            String string = ht1.getString(2132029690);
                            String string2 = ht1.getString(2132029688);
                            ViewOnClickListenerC34509Gah viewOnClickListenerC34509Gah = new ViewOnClickListenerC34509Gah(this, 2);
                            K0Q k0q = AbstractC272018e.A07(this.A01, 66263) == TriState.YES ? new K0Q(this, 3) : null;
                            EMK emkA02 = this.A0A.A02();
                            emkA02.A01 = string.hashCode();
                            emkA02.A07 = string;
                            emkA02.A05 = string2;
                            emkA02.A02 = viewOnClickListenerC34509Gah;
                            emkA02.A03 = k0q;
                            emkA02.A06 = ht1.getString(2132029689);
                            builder.add((Object) emkA02.A01());
                            EL0 el02 = EL0.A0j;
                            C30417EMf c30417EMf = this.A0A;
                            C44811xz c44811xz = this.A05;
                            long jHashCode = immutableListSubList.hashCode() + 31;
                            c30417EMf.A02.A00.get();
                            objA01 = new C59D(c44811xz, C30417EMf.A00(el02, c30417EMf, c30418EMg, immutableListSubList, ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343814953576652L) ? 5 : 4), jHashCode);
                            builder.add(objA01);
                            immutableListA02 = builder.build();
                            break;
                        }
                        immutableListA02 = ImmutableList.m410of();
                        break;
                    case 6:
                        if (!immutableListSubList.isEmpty()) {
                            builder2 = ImmutableList.builder();
                            HT1 ht12 = this.A0C;
                            String string3 = ht12.getString(2132029683);
                            String string4 = ht12.getString(2132029692);
                            ViewOnClickListenerC22733Aqf viewOnClickListenerC22733Aqf2 = new ViewOnClickListenerC22733Aqf(this, string3, i, 1);
                            EMK emkA002 = EMK.A00(this.A0A, string3);
                            emkA002.A05 = string4;
                            emkA002.A02 = viewOnClickListenerC22733Aqf2;
                            builder2.add((Object) emkA002.A01());
                            if (immutableListSubList.size() >= 5) {
                                immutableListSubList = immutableListSubList.subList(0, 5);
                            }
                            immutableListA01 = A01(el0, emu, immutableListSubList, i);
                            builder2.addAll(immutableListA01);
                            immutableListA02 = builder2.build();
                            break;
                        }
                        immutableListA02 = ImmutableList.m410of();
                        break;
                    case 7:
                        if (AbstractC30428EMr.A00().A01() != null) {
                            HT1 ht13 = this.A0C;
                            String string5 = ht13.getString(2132029354);
                            String string6 = ht13.getString(2132018210);
                            String string7 = ht13.getString(2132029353);
                            if (string5 != null && string7 != null && !immutableListSubList.isEmpty()) {
                                builder2 = ImmutableList.builder();
                                emkA00 = this.A0A.A02();
                                emkA00.A01 = string5.hashCode();
                                emkA00.A07 = string5;
                                emkA00.A05 = string7;
                                viewOnClickListenerC22733Aqf = new ViewOnClickListenerC22733Aqf(this, string6, i, 0);
                                emkA00.A02 = viewOnClickListenerC22733Aqf;
                                builder2.add((Object) emkA00.A01());
                                immutableListA01 = A01(el0, emu, immutableListSubList, i);
                                builder2.addAll(immutableListA01);
                                immutableListA02 = builder2.build();
                                break;
                            }
                        }
                        immutableListA02 = ImmutableList.m410of();
                        break;
                    case 9:
                        if (!immutableListSubList.isEmpty()) {
                            EL0 el03 = EL0.A0V;
                            ImmutableList.Builder builder4 = ImmutableList.builder();
                            C4GG it2 = immutableListSubList.iterator();
                            int i2 = 0;
                            while (it2.hasNext()) {
                                G3O g3o = ((C30246EEu) it2.next()).A05;
                                if (g3o != null) {
                                    int i3 = i2 + 1;
                                    int i4 = (i2 % 3) + this.A00;
                                    String strValueOf = String.valueOf(g3o.A00);
                                    String str = g3o.A03;
                                    int iIntValue2 = g3o.A01.intValue();
                                    if (iIntValue2 == 1) {
                                        enumC34131dQ = EnumC34131dQ.A3u;
                                    } else {
                                        if (iIntValue2 != 0) {
                                            throw C18N.A16();
                                        }
                                        enumC34131dQ = EnumC34131dQ.A3y;
                                    }
                                    builder4.add((Object) new C22795Arn(enumC34131dQ, null, null, strValueOf, str, g3o.A02, null, null, new EMM(3, el03, g3o, this), new C36155HGt(i2, 1, fbUserSession, g3o, el03, this), i2, i4));
                                    i2 = i3;
                                }
                            }
                            C1086858p c1086858p = new C1086858p(builder4.build());
                            String string8 = this.A0C.getString(2132029681);
                            this.A00 += Math.min(immutableListSubList.size(), 3);
                            EMK emkA022 = this.A0A.A02();
                            emkA022.A01 = string8.hashCode();
                            emkA022.A07 = string8;
                            immutableListA02 = ImmutableList.m412of((Object) emkA022.A01(), (Object) c1086858p);
                            break;
                        }
                        break;
                    case 10:
                        if (!immutableListSubList.isEmpty()) {
                            C30418EMg c30418EMg2 = new C30418EMg(this, emu, 1);
                            EL0 el04 = EL0.A0g;
                            builder = ImmutableList.builder();
                            AbstractC33281Fmv abstractC33281Fmv = AbstractC33281Fmv.$redex_init_class;
                            builder.add((Object) A00(C0RG.A01));
                            objA01 = this.A0A.A01(this.A05, el04, c30418EMg2, immutableListSubList.subList(0, Math.min(3, immutableListSubList.size())));
                            builder.add(objA01);
                            immutableListA02 = builder.build();
                            break;
                        }
                        immutableListA02 = ImmutableList.m410of();
                        break;
                    case 12:
                    case 13:
                        if (!immutableListSubList.isEmpty()) {
                            builder2 = ImmutableList.builder();
                            AbstractC33281Fmv abstractC33281Fmv2 = AbstractC33281Fmv.$redex_init_class;
                            builder2.add((Object) A00(iOrdinal != 13 ? C0RG.A0N : C0RG.A0C));
                            immutableListA01 = A01(el0, emu, immutableListSubList, -1);
                            builder2.addAll(immutableListA01);
                            immutableListA02 = builder2.build();
                            break;
                        }
                        immutableListA02 = ImmutableList.m410of();
                        break;
                    case 14:
                        if (!immutableListSubList.isEmpty()) {
                            builder2 = ImmutableList.builder();
                            HT1 ht14 = this.A0C;
                            String string9 = ht14.getString(2132029686);
                            String string10 = ht14.getString(2132029692);
                            viewOnClickListenerC22733Aqf = new ViewOnClickListenerC22733Aqf(this, string9, i, 2);
                            emkA00 = this.A0A.A02();
                            emkA00.A01 = string9.hashCode();
                            emkA00.A07 = string9;
                            emkA00.A05 = string10;
                            emkA00.A02 = viewOnClickListenerC22733Aqf;
                            builder2.add((Object) emkA00.A01());
                            immutableListA01 = A01(el0, emu, immutableListSubList, i);
                            builder2.addAll(immutableListA01);
                            immutableListA02 = builder2.build();
                            break;
                        }
                        immutableListA02 = ImmutableList.m410of();
                        break;
                    case 15:
                        if (!immutableListSubList.isEmpty()) {
                            String string11 = this.A0C.getString(2132029693);
                            builder2 = ImmutableList.builder();
                            emkA00 = EMK.A00(this.A0A, string11);
                            builder2.add((Object) emkA00.A01());
                            immutableListA01 = A01(el0, emu, immutableListSubList, i);
                            builder2.addAll(immutableListA01);
                            immutableListA02 = builder2.build();
                            break;
                        }
                        immutableListA02 = ImmutableList.m410of();
                        break;
                    case 16:
                        C24750yX.A0G(fbUserSession, 0);
                        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343308148614998L)) {
                            ImmutableList.m410of();
                            C24750yX.A0G(fbUserSession, 0);
                            if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343308149008216L)) {
                                builder = ImmutableList.builder();
                                String string12 = this.A0C.getString(2132029685);
                                EMK emkA023 = this.A0A.A02();
                                emkA023.A01 = string12.hashCode();
                                emkA023.A07 = string12;
                                objA01 = emkA023.A01();
                                builder.add(objA01);
                                immutableListA02 = builder.build();
                                break;
                            } else {
                                ImmutableList.m410of();
                                immutableListA02 = ImmutableList.m410of();
                                break;
                            }
                        } else {
                            immutableListA02 = A02(emu, immutableListSubList);
                            break;
                        }
                    case 17:
                        C24750yX.A0G(fbUserSession, 0);
                        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343308149008216L)) {
                        }
                        break;
                }
            }
            if (EMB.A00(el0) && !immutableListA02.isEmpty()) {
                i++;
            }
            builder3.addAll(immutableListA02);
        }
        ImmutableList immutableListBuild = builder3.build();
        int size = immutableListBuild.size();
        if (emu.A00 != -1) {
            throw AnonymousClass001.A0L("mNumTotalItems was already set!");
        }
        emu.A00 = size;
        return immutableListBuild;
    }
}
