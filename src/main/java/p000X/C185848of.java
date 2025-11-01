package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.8of */
/* loaded from: classes5.dex */
public final class C185848of {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final FbUserSession A04;
    public final C1Ae A05;
    public final C273418w A06;

    public C185848of(C1Ae c1Ae) {
        this.A05 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        C271918d c271918d = new C271918d(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A04 = fbUserSessionA06;
        this.A03 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSessionA06, 66479);
        this.A01 = C273318u.A03(interfaceC76673fl, 67006);
        this.A06 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSessionA06, 65713);
        this.A02 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSessionA06, 68177);
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    public static final C49W A00(C185848of c185848of) {
        return (C49W) c185848of.A06.A00.get();
    }

    private final String A01(long j) {
        int i;
        Object[] objArr;
        long j2 = j / 1000;
        Context context = this.A00;
        if (j2 < 3600) {
            i = 2132035439;
            objArr = new Object[]{Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)};
        } else {
            i = 2132035438;
            objArr = new Object[]{Long.valueOf(j2 / 3600), Long.valueOf((j2 % 3600) / 60), Long.valueOf(j2 % 60)};
        }
        String string = context.getString(i, objArr);
        if (string == null) {
            C24750yX.A0F(string);
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A02(CallModel callModel, C185848of c185848of) {
        Context context;
        int i;
        int i2 = callModel.inCallState;
        if (i2 == 1) {
            context = c185848of.A00;
            i = 2132035446;
        } else if (i2 == 2) {
            context = c185848of.A00;
            i = 2132035464;
        } else if (i2 != 4) {
            if (i2 != 5) {
                if (i2 != 7) {
                    return null;
                }
                c185848of.A01.A00.get();
                Resources resources = c185848of.A00.getResources();
                C24750yX.A0C(resources);
                String strA01 = C190228xb.A01(resources, callModel.remoteParticipants);
                return ((strA01 == null || strA01.length() == 0) && ((C40531pn) A00(c185848of)).A02 > 0) ? c185848of.A01(A00(c185848of).Afz()) : strA01;
            }
            context = c185848of.A00;
            i = 2132035455;
        }
        return context.getString(i);
    }

    public static final String A03(C185848of c185848of) throws Resources.NotFoundException {
        String string = c185848of.A00.getResources().getString(2132026101);
        C24750yX.A0C(string);
        return string;
    }

    public static final boolean A04(C185848of c185848of) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(c185848of.A05.A00.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317371576627620L);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[LOOP:0: B:82:0x006d->B:107:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A05(CallModel callModel, boolean z, boolean z2) throws Resources.NotFoundException {
        String string;
        Context context;
        int i;
        String string2;
        if (callModel == null) {
            string = this.A00.getString(2132035428);
        } else {
            int i2 = callModel.inCallState;
            if (i2 == 1) {
                context = this.A00;
                i = 2132035446;
                string2 = context.getString(i);
                if (string2 == null) {
                    string = C18O.A0f(context, string2, 2132035425);
                }
            } else {
                if (i2 == 2) {
                    context = this.A00;
                    i = 2132035484;
                } else if (i2 != 4) {
                    if (i2 != 5) {
                        if (i2 == 7) {
                            C273418w.A0G(this.A01);
                            context = this.A00;
                            Resources resourcesA0F = C18N.A0F(context);
                            ArrayList arrayList = callModel.remoteParticipants;
                            if (z2) {
                                C24750yX.A0B(arrayList);
                                if (arrayList.isEmpty()) {
                                    string2 = null;
                                    if (z && ((C40531pn) A00(this)).A02 > 0) {
                                        string2 = A01(A00(this).Afz());
                                    }
                                    if (string2 == null) {
                                    }
                                } else {
                                    int i3 = 0;
                                    Integer[] numArr = {7, AbstractC165607oQ.A11(), 6, 2};
                                    loop0: while (true) {
                                        int iIntValue = numArr[i3].intValue();
                                        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
                                            i3++;
                                            if (i3 < 4) {
                                            }
                                        } else {
                                            Iterator it = arrayList.iterator();
                                            while (it.hasNext()) {
                                                if (((CallParticipant) it.next()).state == iIntValue) {
                                                    string2 = C190228xb.A00(resourcesA0F, iIntValue);
                                                    break loop0;
                                                }
                                            }
                                            i3++;
                                            if (i3 < 4) {
                                                string2 = resourcesA0F.getString(2132035192);
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else {
                                string2 = C190228xb.A01(resourcesA0F, arrayList);
                            }
                            if (string2 == null || string2.length() == 0) {
                                if (z) {
                                    string2 = A01(A00(this).Afz());
                                }
                            }
                            if (string2 == null) {
                            }
                        }
                        string = this.A00.getString(2132035428);
                    } else {
                        context = this.A00;
                        i = 2132035455;
                    }
                }
                string2 = context.getString(i);
                if (string2 == null) {
                }
            }
        }
        C24750yX.A0C(string);
        return string;
    }

    public final String A06(String str, boolean z, boolean z2) {
        String string;
        int i;
        if (str == null || str.length() == 0) {
            string = this.A00.getString(2132035374);
        } else {
            Context context = this.A00;
            if (z) {
                i = 2132035378;
            } else {
                i = 2132035377;
                if (z2) {
                    i = 2132035373;
                }
            }
            string = context.getString(i, str);
        }
        if (string == null) {
            C24750yX.A0F(string);
        }
        return string;
    }
}
