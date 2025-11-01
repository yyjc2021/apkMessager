package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.photo.RefreshableMedia;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Qo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133896Qo implements C67T {
    public static final C133896Qo A01 = new C133896Qo();
    public static final C273418w A00 = C273518x.A00(69022);

    public static final C6FQ A00(C6DJ c6dj, final InterfaceC165077nI interfaceC165077nI, final int i) {
        if (!C6DK.A02(interfaceC165077nI, i)) {
            return null;
        }
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        return new C134206Ru(new InterfaceC165047nF(fbUserSessionA06, interfaceC165077nI, i) { // from class: X.6Rt
            public final int A00;
            public final FbUserSession A01;
            public final InterfaceC165077nI A02;

            {
                C24750yX.A0G(fbUserSessionA06, 1);
                this.A01 = fbUserSessionA06;
                this.A02 = interfaceC165077nI;
                this.A00 = i;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public int Ae6(C6DJ c6dj2) {
                Integer nullableInteger = ((ECS) c6dj2).mResultSet.getNullableInteger(0, 196);
                return (nullableInteger == null || nullableInteger.intValue() != AbstractC139906gg.A00(C0RG.A0N)) ? 0 : 2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String Ae7(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getString(0, 190);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String Ah7(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getString(0, 48);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public Integer Ah8(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getNullableInteger(0, 46);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String Ah9(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getString(0, 47);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public Long AhA(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getNullableLong(0, 51);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String AhB(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getString(0, 44);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String AhC(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getString(0, 45);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String AhD(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getString(0, 58);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public Integer AhE(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getNullableInteger(0, 56);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String AhF(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getString(0, 57);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public Long AhG(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getNullableLong(0, 61);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String AhH(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getString(0, 54);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String AhI(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getString(0, 55);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String AhJ(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getString(0, 68);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public Integer AhK(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getNullableInteger(0, 66);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String AhL(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getString(0, 67);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public Long AhM(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getNullableLong(0, 71);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String AhN(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getString(0, 64);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String AhO(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getString(0, 65);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public Uri Anx(C6DJ c6dj2) {
                C134166Rq c134166Rq = (C134166Rq) C273418w.A0D(C133896Qo.A00);
                ECS ecs = (ECS) c6dj2;
                String strA04 = ((C0C9) C273418w.A0D(c134166Rq.A00)).A04(ecs.mResultSet.getNullableLong(0, 83), ecs.mResultSet.getString(0, 81), ecs.mResultSet.getString(0, 82), false);
                if (strA04 == null || AbstractC18130li.A0Q(strA04)) {
                    return null;
                }
                return AbstractC93754aD.A0H(strA04, c134166Rq.A01);
            }

            @Override // p000X.InterfaceC165047nF
            public Uri ArE(C6DJ c6dj2) {
                return ((C134166Rq) C273418w.A0D(C133896Qo.A00)).A02(c6dj2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public C6SD ArG(C6DJ c6dj2) {
                Integer nullableInteger = ((ECS) c6dj2).mResultSet.getNullableInteger(0, 219);
                if (nullableInteger == null) {
                    return C6SD.A04;
                }
                C6SD c6sd = (C6SD) C6SD.A00.get(nullableInteger);
                return c6sd == null ? C6SD.A06 : c6sd;
            }

            @Override // p000X.InterfaceC165047nF
            public Integer AyJ(C6DJ c6dj2) {
                return null;
            }

            @Override // p000X.InterfaceC165047nF
            public Uri Ayj(C6DJ c6dj2) {
                return ((C134166Rq) C273418w.A0D(C133896Qo.A00)).A04(c6dj2, 0);
            }

            @Override // p000X.InterfaceC165047nF
            public String Azq(C6DJ c6dj2) {
                return this.A02.BIV(this.A00);
            }

            @Override // p000X.InterfaceC165047nF
            public int B3w(C6DJ c6dj2) {
                return 0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String B5y(C6DJ c6dj2) {
                return ((ECS) c6dj2).mResultSet.getString(0, 18);
            }

            @Override // p000X.InterfaceC165047nF
            public String B79(C6DJ c6dj2) {
                return null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public RefreshableMedia B9B(C6DJ c6dj2) {
                ECS ecs = (ECS) c6dj2;
                if (ecs.mResultSet.getString(0, 26) == null) {
                    return null;
                }
                String strA16 = AbstractC93734aB.A16(ecs, 0, 26);
                String string = ecs.mResultSet.getString(0, 27);
                Long nullableLong = ecs.mResultSet.getNullableLong(0, 28);
                RefreshableMedia refreshableMedia = new RefreshableMedia();
                refreshableMedia.A00 = nullableLong;
                refreshableMedia.A01 = string;
                refreshableMedia.A02 = strA16;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return refreshableMedia;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public String BK8(C6DJ c6dj2) {
                ECS ecs = (ECS) c6dj2;
                String string = ecs.mResultSet.getString(0, 102);
                return string == null ? ecs.mResultSet.getString(0, 77) : string;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0189  */
            /* JADX WARN: Type inference failed for: r0v14, types: [X.BTD] */
            /* JADX WARN: Type inference failed for: r18v0, types: [X.6DJ] */
            /* JADX WARN: Type inference failed for: r4v0 */
            /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable, java.util.List] */
            /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Iterable, java.util.AbstractCollection, java.util.ArrayList, java.util.List] */
            /* JADX WARN: Type inference failed for: r4v5, types: [java.util.List] */
            @Override // p000X.InterfaceC165047nF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public BTI BPS(C6DJ c6dj2) {
                ?? A1S;
                Integer num;
                String strA0w;
                C9HV c9hvA00 = AbstractC138886ev.A00(c6dj2);
                C134166Rq c134166Rq = (C134166Rq) C273418w.A0D(C133896Qo.A00);
                ECS ecs = (ECS) c6dj2;
                String string = ecs.mResultSet.getString(0, 141);
                String string2 = ecs.mResultSet.getString(0, 143);
                if (string == null || AbstractC18130li.A0Q(string)) {
                    A1S = 0;
                } else {
                    List listA0w = C18O.A0w(string, ", ", 0);
                    A1S = AnonymousClass177.A1S(listA0w);
                    Iterator it = listA0w.iterator();
                    while (it.hasNext()) {
                        C18N.A1L(AbstractC18130li.A0A(AnonymousClass001.A0h(it)), A1S);
                    }
                    if (string2 != null && !AbstractC18130li.A0Q(string2)) {
                        List listA0w2 = C18O.A0w(string2, ", ", 0);
                        ArrayList arrayListA1S = AnonymousClass177.A1S(listA0w2);
                        Iterator it2 = listA0w2.iterator();
                        while (it2.hasNext()) {
                            C18N.A1L(AbstractC18130li.A0A(AnonymousClass001.A0h(it2)), arrayListA1S);
                        }
                        if (A1S.size() == arrayListA1S.size()) {
                            Iterator it3 = A1S.iterator();
                            Iterator it4 = arrayListA1S.iterator();
                            ArrayList arrayListA0u = AnonymousClass001.A0u(Math.min(AnonymousClass177.A1Q(A1S, 10), AnonymousClass177.A1Q(arrayListA1S, 10)));
                            while (it3.hasNext() && it4.hasNext()) {
                                arrayListA0u.add(((C0C9) C273418w.A0D(c134166Rq.A00)).A04(null, (String) it3.next(), AnonymousClass001.A0h(it4), false));
                            }
                            A1S = AbstractC12100Xa.A0j(arrayListA0u);
                        }
                    }
                }
                if (A1S != 0 && !A1S.isEmpty()) {
                    String string3 = ecs.mResultSet.getString(0, 201);
                    int i2 = 0;
                    List listA0w3 = string3 != null ? C18O.A0w(string3, ", ", 0) : null;
                    String string4 = ecs.mResultSet.getString(0, 202);
                    numA00 = string4 != null ? AbstractC157637aM.A00(string4) : null;
                    String string5 = ecs.mResultSet.getString(0, 203);
                    if (string5 == null) {
                        string5 = "";
                    }
                    List listA0w4 = C18O.A0w(string5, ", ", 0);
                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA0w4);
                    Iterator it5 = listA0w4.iterator();
                    while (it5.hasNext()) {
                        String strA0r = AbstractC93744aC.A0r(AnonymousClass001.A0h(it5));
                        String str = "GAME";
                        if (!C24750yX.areEqual(strA0r, "GAME_ENABLED") && !C24750yX.areEqual(strA0r, "GAME_DISABLED")) {
                            str = null;
                        }
                        arrayListA1S2.add(str);
                    }
                    if (listA0w3 != null) {
                        listA0w3.size();
                        A1S.size();
                    }
                    ArrayList arrayListA1S3 = AnonymousClass177.A1S(A1S);
                    for (Object obj : A1S) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        String str2 = (String) obj;
                        if (listA0w3 == null || (strA0w = C18N.A0w(listA0w3, i2)) == null) {
                            num = C0RG.A01;
                        } else if (strA0w.equals("SMALL")) {
                            num = C0RG.A00;
                        } else if (!strA0w.equals("MEDIUM")) {
                            if (!strA0w.equals("LARGE")) {
                                throw AnonymousClass001.A0L(strA0w);
                            }
                            num = C0RG.A0C;
                        }
                        arrayListA1S3.add(new BTH((UserKey) null, num, str2, (String) AbstractC12100Xa.A0a(arrayListA1S2, i2), (String) null));
                        i2 = i3;
                    }
                    if (numA00 == null) {
                        numA00 = C0RG.A00;
                    }
                    numA00 = new BTD(numA00, arrayListA1S3, 8);
                }
                if (c9hvA00 == null && numA00 == null) {
                    return null;
                }
                return new BTI(0, numA00, c9hvA00);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public Integer BPV(C6DJ c6dj2) {
                Integer nullableInteger = ((ECS) c6dj2).mResultSet.getNullableInteger(0, 38);
                if (nullableInteger != null && nullableInteger.intValue() == 4) {
                    return 4;
                }
                return C6SC.A00.A01(c6dj2.BPU(), c6dj2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC165047nF
            public C186328po CwL(C6DJ c6dj2) {
                Integer nullableInteger;
                Integer num;
                ECS ecs = (ECS) c6dj2;
                String string = ecs.mResultSet.getString(0, 80);
                if (string == null || (nullableInteger = ecs.mResultSet.getNullableInteger(0, 195)) == null) {
                    return null;
                }
                int iIntValue = nullableInteger.intValue();
                if (iIntValue == 1) {
                    num = C0RG.A00;
                } else if (iIntValue == 2) {
                    num = C0RG.A01;
                } else if (iIntValue == 4) {
                    num = C0RG.A0C;
                } else if (iIntValue == 5) {
                    num = C0RG.A0N;
                } else if (iIntValue == 6) {
                    num = C0RG.A0Y;
                } else if (iIntValue == 7) {
                    num = C0RG.A0u;
                } else {
                    if (iIntValue != 9) {
                        return null;
                    }
                    num = C0RG.A15;
                }
                return new C186328po(string, num);
            }

            @Override // p000X.InterfaceC165047nF
            public Boolean D7v(C6DJ c6dj2) {
                return null;
            }
        }).A02(fbUserSessionA06, c6dj);
    }

    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        C24750yX.A0G(interfaceC165077nI, 1);
        C24750yX.A0G(c6d4, 7);
        return A00(c6dj, interfaceC165077nI, i);
    }
}
