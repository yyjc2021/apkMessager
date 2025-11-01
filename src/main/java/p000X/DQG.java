package p000X;

import android.view.View;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes6.dex */
public final class DQG implements E89 {

    /* renamed from: $t */
    public final int f1271$t;
    public final Object A00;

    public DQG(Object obj, int i) {
        this.f1271$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c1 A[PHI: r2
      0x00c1: PHI (r2v15 int) = (r2v14 int), (r2v18 int), (r2v19 int) binds: [B:43:0x008d, B:45:0x0090, B:47:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.E89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CIg(View view, Object obj) {
        C27129CpL c27129CpL;
        String str;
        String str2;
        B52 b52;
        C81443qI c81443qI;
        C81443qI c81443qI2;
        EnumC81693qi enumC81693qi;
        EnumC131656Hr enumC131656Hr;
        EnumC81693qi enumC81693qi2;
        Long l;
        EnumC26005CNf enumC26005CNfA00;
        EnumC26006CNg enumC26006CNg;
        C81443qI c81443qI3;
        int i;
        switch (this.f1271$t) {
            case 0:
                C24750yX.A0G(obj, 1);
                C26744Cir c26744Cir = ((C24316Bdp) this.A00).A01;
                String str3 = (String) obj;
                C24750yX.A0G(str3, 0);
                C6S c6s = c26744Cir.A00;
                C0M4 c0m4 = c6s.A02;
                if (c0m4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (str3.equals(AbstractC33281bc.A00(((C33271bb) c0m4.get()).A00()))) {
                    return;
                }
                for (Integer num : AbstractC33281bc.A00) {
                    if (C24750yX.areEqual(AbstractC33281bc.A00(num), str3)) {
                        C0M4 c0m42 = c6s.A02;
                        if (c0m42 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C33271bb c33271bb = (C33271bb) c0m42.get();
                        C24750yX.A0G(num, 0);
                        C48c c48cA0A = C273418w.A0A(c33271bb.A00);
                        c48cA0A.CkF(c33271bb.A01, AbstractC33281bc.A00(num));
                        c48cA0A.commit();
                        C0M4 c0m43 = c6s.A02;
                        if (c0m43 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Integer numA00 = ((C33271bb) c0m43.get()).A00();
                        C0M4 c0m44 = c6s.A04;
                        if (c0m44 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C96934gO c96934gO = (C96934gO) c0m44.get();
                        int iIntValue = numA00.intValue();
                        int i2 = 1;
                        if (iIntValue != 0) {
                            i2 = 2;
                            if (iIntValue != 2) {
                                i2 = 3;
                                if (iIntValue != 1) {
                                    i2 = 0;
                                }
                            }
                        }
                        SettableFuture settableFutureA0f = C18N.A0f();
                        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c96934gO.A01);
                        C22388Ako c22388AkoA00 = C22388Ako.A00(settableFutureA0f, 149);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388AkoA00);
                        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C28285DTf(i2, 1, mailboxFeatureA0Z, mailboxFutureImplA06), false);
                        C0M4 c0m45 = c6s.A01;
                        if (c0m45 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        D8L d8l = (D8L) c0m45.get();
                        if (c6s.A00 == null) {
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d8l.A00), C18M.A00(1874));
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("msgr_setting_accessibility_session_id", d8l.A01);
                            c62112rgA0A.A7f("msgr_setting_accessibilty_subsection_session_id", "");
                            c62112rgA0A.A0F("accessibility_type");
                            int i3 = 1;
                            if (iIntValue == 0) {
                                i3 = 0;
                            } else if (iIntValue == 2) {
                                i3 = 2;
                            } else if (iIntValue != 1) {
                                i3 = 3;
                            }
                            C62112rg.A07(c62112rgA0A, "setting_value", i3);
                            c62112rgA0A.Beo();
                            return;
                        }
                        return;
                    }
                }
                return;
            case 1:
                C24750yX.A0G(obj, 1);
                C26765CjC c26765CjC = ((C24329Be2) this.A00).A02;
                CL5 cl5 = (CL5) obj;
                C24750yX.A0G(cl5, 0);
                C23121AxX c23121AxX = (C23121AxX) c26765CjC.A00.A05.getValue();
                c23121AxX.A03.A00(c23121AxX.A01, cl5);
                CL5 cl52 = (CL5) c23121AxX.A00.getValue();
                if (cl52 == null) {
                    cl52 = CL5.A05;
                }
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "avatar_privacy_settings_screen_tap_settings");
                if (c62112rgA0A2.isSampled()) {
                    AbstractC22361AkM.A17(c62112rgA0A2);
                    c62112rgA0A2.A7f("new_setting", C27686Czv.A00(cl5));
                    c62112rgA0A2.A7f("original_setting", C27686Czv.A00(cl52));
                    c62112rgA0A2.Beo();
                }
                C141316jM c141316jM = (C141316jM) c23121AxX.A06.A00.getValue();
                int i4 = cl5.value;
                MailboxFeature mailboxFeature = (MailboxFeature) c141316jM.A03.getValue();
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(mailboxFeature, 0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                if (interfaceExecutorC879147rA0P2.CtE(new C28285DTf(i4, 0, mailboxFeature, mailboxFutureImplA04))) {
                    return;
                }
                mailboxFutureImplA04.cancel(false);
                return;
            case 2:
                C24750yX.A0G(obj, 1);
                C26884Cl8 c26884Cl8 = ((C24368Bef) this.A00).A02;
                EnumC25942CKo enumC25942CKo = (EnumC25942CKo) obj;
                C24750yX.A0G(enumC25942CKo, 0);
                C6G c6g = c26884Cl8.A00;
                C23078Awj c23078Awj = c6g.A01;
                if (c23078Awj == null) {
                    str2 = "viewModel";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                if (c6g.A00 != null) {
                    ((C2S9) C273418w.A0D(c23078Awj.A04)).A06(C22463Am3.A00(enumC25942CKo, c23078Awj, 49), "irb_network_preference", enumC25942CKo.value);
                    int i5 = enumC25942CKo.value;
                    if (i5 == EnumC25942CKo.A03.value) {
                        c27129CpL = (C27129CpL) C273418w.A0D(c6g.A02);
                        str = "IRB_SETTINGS_TOGGLE_WIFI_ONLY_UPLOADS";
                    } else {
                        if (i5 != EnumC25942CKo.A02.value) {
                            return;
                        }
                        c27129CpL = (C27129CpL) C273418w.A0D(c6g.A02);
                        str = "IRB_SETTINGS_TOGGLE_WIFI_AND_CELLULAR_UPLOADS";
                    }
                    AbstractC93744aC.A0O(c27129CpL.A01).flowMarkPoint(c27129CpL.A00, str);
                    return;
                }
                str2 = "fbUserSession";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 3:
                C24750yX.A0G(obj, 1);
                BTF btf = (BTF) obj;
                ((InterfaceC30080E7r) this.A00).CF0((Integer) btf.A01, btf.A00);
                return;
            case 4:
                C24750yX.A0G(obj, 1);
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(AbstractC22360AkL.A0S(obj), "updateState:ActiveStatusRadioButtonGroupLayout.updateSelectedRadioOption");
                    return;
                }
                return;
            case 5:
                C24750yX.A0G(obj, 1);
                C27023CnZ c27023CnZ = (C27023CnZ) ((C24824Bm1) this.A00).A03.A00;
                if (c27023CnZ != null) {
                    String strA0v = AbstractC22356AkH.A0v(obj);
                    boolean zEquals = strA0v.equals("OFF");
                    C27767D3c c27767D3c = c27023CnZ.A00;
                    if (zEquals) {
                        C27767D3c.A00(c27767D3c.A00, c27767D3c, true);
                    } else {
                        C27767D3c.A01(EnumC122555pn.valueOf(strA0v), c27767D3c, true);
                    }
                    C273418w.A0G(c27767D3c.A02);
                    D10.A00(c27767D3c.A01, EnumC122555pn.valueOf(strA0v), "account_settings");
                    return;
                }
                return;
            case 6:
                C24750yX.A0G(obj, 1);
                C27045Cnw c27045Cnw = ((C25121Bqo) this.A00).A09;
                NotesAudienceControlType notesAudienceControlType = (NotesAudienceControlType) obj;
                C24750yX.A0G(notesAudienceControlType, 0);
                b52 = c27045Cnw.A00;
                b52.A09 = notesAudienceControlType;
                int iOrdinal = notesAudienceControlType.ordinal();
                int i6 = 1;
                str2 = "notesCreationLogger";
                if (iOrdinal != 0) {
                    i6 = 2;
                    if (iOrdinal != 1) {
                        i6 = 3;
                        if (iOrdinal == 2) {
                            c81443qI = b52.A07;
                            if (c81443qI != null) {
                                c81443qI.A07(i6);
                                c81443qI2 = b52.A07;
                                if (c81443qI2 != null) {
                                }
                            }
                        } else if (iOrdinal == 3) {
                            c81443qI = b52.A07;
                            if (c81443qI != null) {
                                i6 = 13;
                                c81443qI.A07(i6);
                                c81443qI2 = b52.A07;
                                if (c81443qI2 != null) {
                                }
                            }
                        } else {
                            if (iOrdinal != 4) {
                                throw C18N.A16();
                            }
                            c81443qI = b52.A07;
                            if (c81443qI != null) {
                                i6 = 24;
                                c81443qI.A07(i6);
                                c81443qI2 = b52.A07;
                                if (c81443qI2 != null) {
                                    if (b52.A06 != null) {
                                        enumC81693qi = EnumC81693qi.A0G;
                                        enumC131656Hr = b52.A05;
                                        enumC81693qi2 = b52.A04;
                                        l = b52.A0D;
                                        enumC26005CNfA00 = AbstractC26552Cfa.A00(notesAudienceControlType);
                                        enumC26006CNg = null;
                                        c81443qI2.A08(enumC26005CNfA00, enumC81693qi, enumC81693qi2, enumC26006CNg, enumC131656Hr, l);
                                        b52.A1X();
                                        return;
                                    }
                                    str2 = "fbUserSession";
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            default:
                C24750yX.A0G(obj, 1);
                C27045Cnw c27045Cnw2 = ((C25121Bqo) this.A00).A09;
                int iA01 = AnonymousClass001.A01(obj);
                b52 = c27045Cnw2.A00;
                b52.A01 = iA01;
                str2 = "notesCreationLogger";
                if (iA01 == 3) {
                    c81443qI3 = b52.A07;
                    if (c81443qI3 != null) {
                        i = 19;
                        c81443qI3.A07(i);
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                if (iA01 == 6) {
                    c81443qI3 = b52.A07;
                    if (c81443qI3 != null) {
                        i = 20;
                        c81443qI3.A07(i);
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                if (iA01 == 12) {
                    c81443qI3 = b52.A07;
                    if (c81443qI3 != null) {
                        i = 21;
                        c81443qI3.A07(i);
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                if (iA01 == 24) {
                    c81443qI3 = b52.A07;
                    if (c81443qI3 != null) {
                        i = 22;
                        c81443qI3.A07(i);
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
                c81443qI2 = b52.A07;
                if (c81443qI2 != null) {
                    if (b52.A06 != null) {
                        enumC81693qi = EnumC81693qi.A0j;
                        enumC131656Hr = b52.A05;
                        enumC81693qi2 = b52.A04;
                        l = b52.A0D;
                        enumC26006CNg = iA01 != 3 ? iA01 != 6 ? iA01 != 12 ? EnumC26006CNg.TWENTY_FOUR_HOURS : EnumC26006CNg.TWELVE_HOURS : EnumC26006CNg.SIX_HOURS : EnumC26006CNg.THREE_HOURS;
                        enumC26005CNfA00 = null;
                        c81443qI2.A08(enumC26005CNfA00, enumC81693qi, enumC81693qi2, enumC26006CNg, enumC131656Hr, l);
                        b52.A1X();
                        return;
                    }
                    str2 = "fbUserSession";
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
        }
    }
}
