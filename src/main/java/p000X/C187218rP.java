package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.reactions.customreactions.fragment.CustomReactionFragment;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8rP */
/* loaded from: classes5.dex */
public final class C187218rP implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f480$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C187218rP(Object obj, Object obj2, int i) {
        this.f480$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x018a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x02d4  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        boolean z;
        Integer numA00;
        C62112rg c62112rgA0A;
        int iIntValue;
        C9ZL c9zl;
        C28995Dkl c28995Dkl;
        Object obj2;
        C0AY c0ay;
        int i;
        InterfaceC17470kT interfaceC17470kT;
        ArrayList arrayListA0t;
        InterfaceC17470kT interfaceC17470kT2;
        Object obj3;
        Object[] objArrCopyOf;
        String str;
        switch (this.f480$t) {
            case 0:
                ((InterfaceC21925Acj) this.A00).Bxk((MMO) obj, (C101824pG) this.A01);
                return C0Es.A00;
            case 1:
                BQK bqk = (BQK) obj;
                C170157x8 c170157x8 = (C170157x8) this.A01;
                boolean z2 = false;
                if (bqk == null) {
                    z = false;
                    ((C187078r9) this.A00).A01(z);
                    if (z && bqk != null && (numA00 = C170157x8.A00(c170157x8, bqk)) != null) {
                        c62112rgA0A = C18O.A0A(C273418w.A03(((C206459ql) C273418w.A0D(c170157x8.A02)).A00), "avatar_stickers_measurement_unlockable_sticker_mustache_text_impression");
                        C193359Am c193359Am = new C193359Am();
                        c193359Am.A07("referrer_surface", "message_thread");
                        c193359Am.A07("quest_id", bqk.A02);
                        c193359Am.A07("quest_name", bqk.A05);
                        iIntValue = numA00.intValue();
                        if (iIntValue != 1) {
                            c9zl = C9ZL.UNLOCKABLES_COMPLETE_QUEST;
                        } else {
                            if (iIntValue != 0) {
                                throw C18N.A16();
                            }
                            c9zl = C9ZL.UNLOCKABLES_SEE_ALL_QUESTS;
                        }
                        c193359Am.A01(c9zl, "nux_type");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7h(c193359Am, "event_data");
                            c62112rgA0A.Beo();
                        }
                    }
                } else {
                    if (bqk.A06 && C18P.A1Z(c170157x8.A07)) {
                        C0M4 c0m4 = c170157x8.A01.A00;
                        C6XW c6xw = (C6XW) c0m4.get();
                        FbUserSession fbUserSession = c170157x8.A00;
                        C64B c64bA00 = C6XW.A00(c6xw);
                        C28061Ce c28061Ce = C5U1.A0F;
                        long jAxM = C64B.A00(c64bA00).AxM(C64B.A01(fbUserSession, c28061Ce), -1L);
                        Long lValueOf = Long.valueOf(jAxM);
                        if (jAxM <= 0) {
                            lValueOf = null;
                        }
                        long jA0B = C18N.A0B(AbstractC165617oR.A0Q(c170157x8.A04), 72624108814403140L);
                        if (lValueOf == null || System.currentTimeMillis() - lValueOf.longValue() > TimeUnit.HOURS.toMillis(jA0B)) {
                            z2 = true;
                            C6XW c6xw2 = (C6XW) c0m4.get();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C48c c48cEdit = C64B.A00(C6XW.A00(c6xw2)).edit();
                            c48cEdit.CkB(C64B.A01(fbUserSession, c28061Ce), jCurrentTimeMillis);
                            c48cEdit.commit();
                        }
                    }
                    if ((!bqk.A06 && C18P.A1Z(c170157x8.A06)) || z2) {
                        z = true;
                    }
                    ((C187078r9) this.A00).A01(z);
                    if (z) {
                        c62112rgA0A = C18O.A0A(C273418w.A03(((C206459ql) C273418w.A0D(c170157x8.A02)).A00), "avatar_stickers_measurement_unlockable_sticker_mustache_text_impression");
                        C193359Am c193359Am2 = new C193359Am();
                        c193359Am2.A07("referrer_surface", "message_thread");
                        c193359Am2.A07("quest_id", bqk.A02);
                        c193359Am2.A07("quest_name", bqk.A05);
                        iIntValue = numA00.intValue();
                        if (iIntValue != 1) {
                        }
                        c193359Am2.A01(c9zl, "nux_type");
                        if (c62112rgA0A.isSampled()) {
                        }
                    }
                }
                return C0Es.A00;
            case 2:
                C48c c48cEdit2 = ((FbSharedPreferences) this.A01).edit();
                c48cEdit2.CkH((C28051Cd) this.A00, obj);
                c48cEdit2.commitImmediately();
                return C0Es.A00;
            case 3:
                AbstractC187598s8 abstractC187598s8 = (AbstractC187598s8) this.A01;
                abstractC187598s8.A01(AM2.A00, new C9IU((List) obj, 0));
                ((Function1) this.A00).invoke(AbstractC1519979g.A00(abstractC187598s8, AbstractC147366u7.A00(C0RG.A00), null));
                return C0Es.A00;
            case 4:
                if (C28995Dkl.A00(10, interfaceC09350Kg)) {
                    c28995Dkl = (C28995Dkl) interfaceC09350Kg;
                    int i2 = c28995Dkl.A00;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c28995Dkl.A00 = i2 - Integer.MIN_VALUE;
                    } else {
                        c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 10);
                    }
                    obj2 = c28995Dkl.A02;
                    c0ay = C0AY.A02;
                    int i3 = c28995Dkl.A00;
                    i = 1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        if (obj2 instanceof C0AK) {
                            C0AX.A01(obj2);
                        }
                        interfaceC17470kT = (InterfaceC17470kT) this.A00;
                        arrayListA0t = AnonymousClass001.A0t();
                        for (Object obj4 : (List) obj) {
                            if (C6V3.A0N.contains(((C51012Nm) obj4).A05)) {
                                arrayListA0t.add(obj4);
                            }
                        }
                        c28995Dkl.A00 = i;
                        obj3 = arrayListA0t;
                        interfaceC17470kT2 = interfaceC17470kT;
                        if (interfaceC17470kT2.emit(obj3, c28995Dkl) == c0ay) {
                            return c0ay;
                        }
                    }
                }
                return C0Es.A00;
            case 5:
                if (C28995Dkl.A00(21, interfaceC09350Kg)) {
                    c28995Dkl = (C28995Dkl) interfaceC09350Kg;
                    int i4 = c28995Dkl.A00;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c28995Dkl.A00 = i4 - Integer.MIN_VALUE;
                    } else {
                        c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 21);
                    }
                    obj2 = c28995Dkl.A02;
                    c0ay = C0AY.A02;
                    int i5 = c28995Dkl.A00;
                    i = 1;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        if (obj2 instanceof C0AK) {
                            C0AX.A01(obj2);
                        }
                        interfaceC17470kT = (InterfaceC17470kT) this.A00;
                        arrayListA0t = AnonymousClass001.A0t();
                        for (Object obj5 : (List) obj) {
                            C51012Nm c51012Nm = (C51012Nm) obj5;
                            C461921i c461921i = (C461921i) this.A01;
                            List list = C461921i.A09;
                            if (c51012Nm.A02 < 1 && C461921i.A09.contains(c51012Nm.A04) && c51012Nm.A05 == EnumC79923nS.A05) {
                                if (!((InterfaceC056402f) ((C182778iv) c461921i.A07.getValue()).A01.getValue()).contains(AbstractC10760Rg.A0k("safety_interventions_prefs_", Uri.encode(String.valueOf(c51012Nm.A01)), "_counter"))) {
                                    arrayListA0t.add(obj5);
                                }
                            }
                        }
                        c28995Dkl.A00 = i;
                        obj3 = arrayListA0t;
                        interfaceC17470kT2 = interfaceC17470kT;
                        if (interfaceC17470kT2.emit(obj3, c28995Dkl) == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 6:
                if (C28995Dkl.A00(47, interfaceC09350Kg)) {
                    c28995Dkl = (C28995Dkl) interfaceC09350Kg;
                    int i6 = c28995Dkl.A00;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c28995Dkl.A00 = i6 - Integer.MIN_VALUE;
                    } else {
                        c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 47);
                    }
                    obj2 = c28995Dkl.A02;
                    c0ay = C0AY.A02;
                    int i7 = c28995Dkl.A00;
                    i = 2;
                    if (i7 != 0) {
                        if (i7 != 1 && i7 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        C0AX.A01(obj2);
                        interfaceC17470kT = (InterfaceC17470kT) this.A00;
                        Number number = (Number) obj;
                        if (number != null) {
                            long jA07 = AbstractC93734aB.A07(number.longValue());
                            long j = jA07 / 3600;
                            long j2 = jA07 - (3600 * j);
                            long j3 = j2 / 60;
                            long j4 = j2 - (60 * j3);
                            Locale locale = Locale.US;
                            if (j == 0) {
                                objArrCopyOf = Arrays.copyOf(AbstractC93754aD.A1a(j3, j4), 2);
                                str = "%d:%02d";
                            } else {
                                objArrCopyOf = Arrays.copyOf(new Object[]{Long.valueOf(j), Long.valueOf(j3), Long.valueOf(j4)}, 3);
                                str = "%d:%02d:%02d";
                            }
                            String strA0x = C18N.A0x(locale, str, objArrCopyOf);
                            c28995Dkl.A01 = interfaceC17470kT;
                            c28995Dkl.A00 = 1;
                            obj3 = strA0x;
                            interfaceC17470kT2 = interfaceC17470kT;
                            if (interfaceC17470kT2.emit(obj3, c28995Dkl) == c0ay) {
                            }
                        } else {
                            arrayListA0t = null;
                            c28995Dkl.A01 = null;
                            c28995Dkl.A00 = i;
                            obj3 = arrayListA0t;
                            interfaceC17470kT2 = interfaceC17470kT;
                            if (interfaceC17470kT2.emit(obj3, c28995Dkl) == c0ay) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            default:
                CustomReactionFragment customReactionFragment = (CustomReactionFragment) this.A01;
                customReactionFragment.A1R().A03((LithoView) this.A00, customReactionFragment.A0F, (ImmutableList) obj);
                return C0Es.A00;
        }
    }
}
