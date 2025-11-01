package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.repository.local.contacts.ContactsMailboxFetcher;
import com.facebook.messaging.search.repository.local.threads.ThreadsMailboxFetcher;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.EFx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30269EFx implements MailboxCallback {

    /* renamed from: $t */
    public final int f1641$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public C30269EFx(int i, Object obj, Object obj2, boolean z) {
        this.f1641$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A02 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0479  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        InterfaceC09350Kg interfaceC09350Kg;
        boolean z;
        List listA0m;
        PicSquare picSquare;
        Integer num;
        long j;
        C03R c03rA17;
        ThreadKey threadKeyA0A;
        C123125qv c123125qv;
        IllegalArgumentException illegalArgumentException;
        String string;
        InterfaceC09250Jq interfaceC09250JqACl;
        String str;
        if (this.f1641$t != 0) {
            C123055qo c123055qo = (C123055qo) ((MailboxNullable) obj).value;
            if (c123055qo != null) {
                ThreadsMailboxFetcher threadsMailboxFetcher = (ThreadsMailboxFetcher) this.A01;
                interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                z = this.A02;
                C123115qu c123115qu = (C123115qu) C273418w.A0D(threadsMailboxFetcher.A02);
                FbUserSession fbUserSession = threadsMailboxFetcher.A00;
                ArrayList arrayListA0v = AbstractC22355AkG.A0v(fbUserSession, 0);
                int iA04 = C18N.A04(c123055qo);
                for (int i = 0; i < iA04; i++) {
                    C0M4 c0m4 = c123115qu.A03.A00;
                    c0m4.get();
                    if (C18N.A1X(C1CO.A05(fbUserSession), 72343054744954325L)) {
                        String string2 = c123055qo.mResultSet.getString(i, 0);
                        C24750yX.A0C(string2);
                        if (Long.parseLong(string2) == -12) {
                            String string3 = c123055qo.mResultSet.getString(i, 0);
                            C24750yX.A0C(string3);
                            ThreadKey threadKeyA09 = ThreadKey.A09(Long.parseLong(string3));
                            C2MQ c2mq = new C2MQ();
                            c2mq.A02(threadKeyA09);
                            String string4 = c123055qo.mResultSet.getString(i, 0);
                            C24750yX.A0C(string4);
                            c2mq.A1Y = Long.valueOf(Long.parseLong(string4));
                            c2mq.A0c = EnumC28011By.A0O;
                            c2mq.A1s = c123055qo.mResultSet.getString(i, 8);
                            c2mq.A1A = new ImmutableList.Builder().build();
                            ThreadSummary threadSummary = new ThreadSummary(c2mq);
                            C23951BSo c23951BSo = new C23951BSo(c123055qo.mResultSet.getString(i, 8), (String) null, (String) null, (String) null, 5);
                            C31777EtC c31777EtCA00 = C123115qu.A00(c123055qo, i);
                            String string5 = c123055qo.mResultSet.getString(i, 0);
                            C24750yX.A0C(string5);
                            c123125qv = new C123125qv(c23951BSo, threadSummary, c31777EtCA00, c123055qo.mResultSet.getNullableLong(i, 3), Long.parseLong(string5));
                        } else {
                            C2M9 c2m9A00 = ((C2M8) c123115qu.A04.A00.get()).A00(c123055qo.mResultSet.getInteger(i, 1));
                            int iOrdinal = c2m9A00.ordinal();
                            if (iOrdinal != 1) {
                                if (iOrdinal != 13) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(AbstractC22351AkC.A00(424));
                                    sb.append(c2m9A00);
                                    illegalArgumentException = new IllegalArgumentException(sb.toString());
                                    Cn8 cn8 = (Cn8) c123115qu.A02.A00.get();
                                    string = c2m9A00.toString();
                                    C24750yX.A0G(string, 1);
                                    interfaceC09250JqACl = ((C0NX) cn8.A00.A00.get()).ACl("mapping", 456986136);
                                    str = "thread_type";
                                } else {
                                    String string6 = c123055qo.mResultSet.getString(i, 0);
                                    C24750yX.A0C(string6);
                                    long j2 = Long.parseLong(string6);
                                    Long nullableLong = c123055qo.mResultSet.getNullableLong(i, 3);
                                    if (nullableLong == null) {
                                        illegalArgumentException = new IllegalArgumentException("Thread private key not found");
                                        string = "ThreadsMailboxMapper";
                                        interfaceC09250JqACl = ((C0NX) C273418w.A0D(((Cn8) c123115qu.A02.A00.get()).A00)).ACl("missing", 456990505);
                                        str = "missing_pk";
                                    } else {
                                        threadKeyA0A = new ThreadKey(C2M9.A01, j2, -1L, -1L, -1L, nullableLong.longValue(), false);
                                    }
                                }
                                interfaceC09250JqACl.A8c(str, string);
                                interfaceC09250JqACl.CxF(illegalArgumentException);
                                interfaceC09250JqACl.report();
                            } else {
                                String string7 = c123055qo.mResultSet.getString(i, 0);
                                C24750yX.A0C(string7);
                                threadKeyA0A = ThreadKey.A0A(Long.parseLong(string7));
                            }
                            C2MQ c2mq2 = new C2MQ();
                            c2mq2.A0i = threadKeyA0A;
                            String string8 = c123055qo.mResultSet.getString(i, 0);
                            C24750yX.A0C(string8);
                            c2mq2.A1Y = Long.valueOf(Long.parseLong(string8));
                            c2mq2.A0c = EnumC28011By.A0M;
                            c2mq2.A1s = c123055qo.mResultSet.getString(i, 8);
                            ImmutableList.Builder builder = ImmutableList.builder();
                            String string9 = c123055qo.mResultSet.getString(i, 9);
                            if (string9 != null || (string9 = c123055qo.mResultSet.getString(i, 20)) != null) {
                                ImmutableList immutableListA01 = AbstractC118585iB.A01(string9);
                                String string10 = c123055qo.mResultSet.getString(i, 10);
                                if (string10 != null) {
                                    builder.addAll(AbstractC118585iB.A00((C0C9) c123115qu.A01.A00.get(), immutableListA01, AbstractC118585iB.A01(string10)));
                                }
                            }
                            ImmutableList immutableListBuild = builder.build();
                            C24750yX.A0C(immutableListBuild);
                            c2mq2.A1A = immutableListBuild;
                            c2mq2.A0N = c123055qo.mResultSet.getLong(i, 16);
                            c0m4.get();
                            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343054744888788L)) {
                                c2mq2.A2L = c123055qo.mResultSet.getBoolean(i, 21);
                            }
                            ThreadSummary threadSummary2 = new ThreadSummary(c2mq2);
                            C23951BSo c23951BSo2 = new C23951BSo(c123055qo.mResultSet.getString(i, 4), c123055qo.mResultSet.getString(i, 5), c123055qo.mResultSet.getString(i, 6), c123055qo.mResultSet.getString(i, 7), 5);
                            C31777EtC c31777EtCA002 = C123115qu.A00(c123055qo, i);
                            String string11 = c123055qo.mResultSet.getString(i, 0);
                            C24750yX.A0C(string11);
                            c123125qv = new C123125qv(c23951BSo2, threadSummary2, c31777EtCA002, c123055qo.mResultSet.getNullableLong(i, 3), Long.parseLong(string11));
                        }
                        arrayListA0v.add(c123125qv);
                    }
                }
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Iterator it = arrayListA0v.iterator();
                while (it.hasNext()) {
                    C123125qv c123125qv2 = (C123125qv) it.next();
                    linkedHashMapA10.put(c123125qv2.A02.A0i.A0z(), c123125qv2);
                }
                listA0m = AbstractC12100Xa.A0m(linkedHashMapA10.values());
                listA0m.size();
                c03rA17 = C18N.A17(listA0m, Boolean.valueOf(z));
            }
            interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
            c03rA17 = null;
        } else {
            ECS ecsA0e = AbstractC22352AkD.A0e(obj);
            if (ecsA0e != null) {
                ContactsMailboxFetcher contactsMailboxFetcher = (ContactsMailboxFetcher) this.A01;
                interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                z = this.A02;
                C123245rB c123245rB = (C123245rB) C273418w.A0D(contactsMailboxFetcher.A02);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int iA042 = C18N.A04(ecsA0e);
                for (int i2 = 0; i2 < iA042; i2++) {
                    String string12 = ecsA0e.mResultSet.getString(i2, 2);
                    C24750yX.A0F(string12);
                    C1CP c1cp = new C1CP();
                    c1cp.A01(EnumC27841Bf.FACEBOOK, ecsA0e.mResultSet.getString(i2, 0));
                    c1cp.A0v = string12;
                    c1cp.A0w = ecsA0e.mResultSet.getString(i2, 4);
                    c1cp.A0y = ecsA0e.mResultSet.getString(i2, 5);
                    c1cp.A1H = ecsA0e.mResultSet.getString(i2, 8);
                    c1cp.A1O = ecsA0e.mResultSet.getString(i2, 7);
                    Double nullableDouble = ecsA0e.mResultSet.getNullableDouble(i2, 21);
                    c1cp.A01 = nullableDouble != null ? (float) nullableDouble.doubleValue() : 0.0f;
                    String strA03 = ((C0C9) c123245rB.A02.A00.get()).A03(ecsA0e.mResultSet.getNullableLong(i2, 17), ecsA0e.mResultSet.getString(i2, 15), ecsA0e.mResultSet.getString(i2, 16));
                    if (strA03 == null || strA03.length() == 0) {
                        picSquare = null;
                    } else {
                        Integer numA01 = ((C30761Pn) c123245rB.A03.A00.get()).A02().A01();
                        picSquare = new PicSquare(new PicSquareUrlWithSize(numA01 != null ? numA01.intValue() : 0, strA03));
                    }
                    c1cp.A0h = picSquare;
                    c1cp.A27 = ecsA0e.mResultSet.getInteger(i2, 11) == 20;
                    c1cp.A2K = ecsA0e.mResultSet.getInteger(i2, 11) == 22;
                    int integer = ecsA0e.mResultSet.getInteger(i2, 11);
                    if (integer == 4) {
                        c1cp.A1W = C18M.A00(143);
                        c1cp.A2G = true;
                    } else if (integer == 22) {
                        c1cp.A2K = true;
                    }
                    long jIntValue = ecsA0e.mResultSet.getNullableInteger(i2, 18) != null ? r0.intValue() : 0L;
                    c1cp.A0E = jIntValue;
                    Long nullableLong2 = ecsA0e.mResultSet.getNullableLong(i2, 19);
                    long jLongValue = nullableLong2 != null ? nullableLong2.longValue() : 0L;
                    c1cp.A0F = jLongValue;
                    Capabilities capabilitiesA03 = Capabilities.A01.A03(new long[]{jIntValue, jLongValue});
                    c1cp.A2J = capabilitiesA03.A00(26);
                    c1cp.A2M = capabilitiesA03.A00(23);
                    C0M4 c0m42 = c123245rB.A04.A00;
                    c0m42.get();
                    FbUserSession fbUserSession2 = c123245rB.A01;
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343054744888788L)) {
                        c1cp.A1w = capabilitiesA03.A00(83);
                    }
                    c0m42.get();
                    boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343054744823251L);
                    c0m42.get();
                    boolean zA1X = C18N.A1X(C1CO.A05(fbUserSession2), 72343054744757714L);
                    int integer2 = ecsA0e.mResultSet.getInteger(i2, 10);
                    int integer3 = ecsA0e.mResultSet.getInteger(i2, 11);
                    boolean z2 = false;
                    if (zAc4) {
                        Integer nullableInteger = ecsA0e.mResultSet.getNullableInteger(i2, 12);
                        int iIntValue = nullableInteger != null ? nullableInteger.intValue() : 0;
                        if (integer3 == 16) {
                            c1cp.A1W = "user";
                            c1cp.A0P = C1CR.A03;
                            c1cp.A20 = true;
                            c1cp.A03(C0RG.A0N);
                            String string13 = c123245rB.A00.getString(2132032694);
                            C24750yX.A0C(string13);
                            c1cp.A1X = string13;
                            if (integer2 == 2) {
                            }
                        } else {
                            if (integer2 == 1) {
                                c1cp.A1W = "user";
                                c1cp.A0P = C1CR.A03;
                                if (iIntValue == 1) {
                                    num = C0RG.A0N;
                                }
                                c1cp.A03(num);
                            }
                            if (integer3 != 5) {
                            }
                            z2 = true;
                        }
                    } else {
                        num = C0RG.A01;
                        c1cp.A03(num);
                        if (integer3 != 5 || integer3 == 6) {
                            z2 = true;
                        } else if (integer2 == 2) {
                        }
                    }
                    if ((zAc4 || zA1X) && z2) {
                        c1cp.A1W = "page";
                        c1cp.A0P = C1CR.A08;
                    } else {
                        c1cp.A1W = "user";
                    }
                    c0m42.get();
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343054744888788L)) {
                        c1cp.A1i = ecsA0e.mResultSet.getBoolean(i2, 26);
                    }
                    c1cp.A0P = C1CR.A03;
                    c1cp.A0j = C2LF.A00(Integer.valueOf(ecsA0e.mResultSet.getInteger(i2, 13)));
                    User user = new User(c1cp);
                    C186438pz c186438pz = new C186438pz(ecsA0e.mResultSet.getString(i2, 9), ecsA0e.mResultSet.getString(i2, 6), 1);
                    int integer4 = ecsA0e.mResultSet.getInteger(i2, 24);
                    Double nullableDouble2 = ecsA0e.mResultSet.getNullableDouble(i2, 21);
                    double dDoubleValue = nullableDouble2 != null ? nullableDouble2.doubleValue() : 0.0d;
                    int integer5 = ecsA0e.mResultSet.getInteger(i2, 20);
                    Integer nullableInteger2 = ecsA0e.mResultSet.getNullableInteger(i2, 12);
                    if (nullableInteger2 == null) {
                        j = 1;
                    } else {
                        int iIntValue2 = nullableInteger2.intValue();
                        if (iIntValue2 == 2) {
                            j = 3;
                        } else if (iIntValue2 == 3) {
                            j = 2;
                        }
                    }
                    arrayListA0t.add(new C123255rC(c186438pz, new C31778EtD(string12, ecsA0e.mResultSet.getString(i2, 23), dDoubleValue, integer4, integer5, j), user));
                }
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                Iterator it2 = arrayListA0t.iterator();
                while (it2.hasNext()) {
                    C123255rC c123255rC = (C123255rC) it2.next();
                    linkedHashMapA102.put(c123255rC.A02.A17, c123255rC);
                }
                listA0m = AbstractC12100Xa.A0m(linkedHashMapA102.values());
                c03rA17 = C18N.A17(listA0m, Boolean.valueOf(z));
            }
            interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
            c03rA17 = null;
        }
        interfaceC09350Kg.resumeWith(c03rA17);
    }
}
