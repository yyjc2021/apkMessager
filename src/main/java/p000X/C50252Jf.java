package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: X.2Jf */
/* loaded from: classes2.dex */
public final class C50252Jf {
    public static final String A04 = Locale.CHINESE.getLanguage().toLowerCase();
    public static final String A05 = Locale.JAPANESE.getLanguage().toLowerCase();
    public static final String A06 = Locale.KOREAN.getLanguage().toLowerCase();
    public final HashMap A03 = new HashMap();
    public final C50262Jg A02 = new C50262Jg(this);
    public C0M4 A00 = new C271918d(32775);
    public String A01 = Locale.getDefault().getLanguage().toLowerCase();

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.2Jf) */
    public static synchronized C50262Jg A00(final C50252Jf c50252Jf, Integer num) {
        C50262Jg c50262Jg;
        synchronized (c50252Jf) {
            HashMap map = c50252Jf.A03;
            c50262Jg = (C50262Jg) map.get(num);
            if (c50262Jg == null) {
                if (num.intValue() == 3) {
                    c50262Jg = new C50262Jg() { // from class: X.3jf
                        {
                            super(this.A00);
                        }

                        @Override // p000X.C50262Jg
                        public String A00(String str) {
                            C50252Jf c50252Jf2 = this.A00;
                            String str2 = C50252Jf.A04;
                            ArrayList arrayListA01 = ((C77923jg) c50252Jf2.A00.get()).A01(str);
                            if (arrayListA01.size() <= 0) {
                                return str;
                            }
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            Iterator it = arrayListA01.iterator();
                            while (it.hasNext()) {
                                C4U8 c4u8 = (C4U8) it.next();
                                int i = c4u8.A00;
                                int length = sbA0k.length();
                                if (2 == i) {
                                    if (length > 0) {
                                        sbA0k.append(' ');
                                    }
                                    sbA0k.append(c4u8.A02);
                                } else {
                                    if (length > 0) {
                                    }
                                    sbA0k.append(c4u8.A01);
                                }
                                sbA0k.append(' ');
                                sbA0k.append(c4u8.A01);
                            }
                            return sbA0k.toString();
                        }

                        @Override // p000X.C50262Jg
                        public Iterator A01(String str) {
                            String str2;
                            HashSet hashSetA0x = AnonymousClass001.A0x();
                            C50252Jf c50252Jf2 = this.A00;
                            String str3 = C50252Jf.A04;
                            ArrayList arrayListA01 = ((C77923jg) c50252Jf2.A00.get()).A01(str);
                            int size = arrayListA01.size();
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            StringBuilder sbA0k3 = AnonymousClass001.A0k();
                            for (int i = size - 1; i >= 0; i--) {
                                C4U8 c4u8 = (C4U8) arrayListA01.get(i);
                                if (2 == c4u8.A00) {
                                    sbA0k.insert(0, c4u8.A02);
                                    str2 = c4u8.A02;
                                } else if (1 != c4u8.A00) {
                                    sbA0k3.insert(0, c4u8.A01);
                                    hashSetA0x.add(sbA0k3.toString());
                                    hashSetA0x.add(sbA0k.toString());
                                    hashSetA0x.add(sbA0k2.toString());
                                } else {
                                    if (sbA0k.length() > 0) {
                                        sbA0k.insert(0, ' ');
                                    }
                                    if (sbA0k3.length() > 0) {
                                        sbA0k3.insert(0, ' ');
                                    }
                                    sbA0k.insert(0, c4u8.A01);
                                    str2 = c4u8.A01;
                                }
                                sbA0k2.insert(0, str2.charAt(0));
                                sbA0k3.insert(0, c4u8.A01);
                                hashSetA0x.add(sbA0k3.toString());
                                hashSetA0x.add(sbA0k.toString());
                                hashSetA0x.add(sbA0k2.toString());
                            }
                            return hashSetA0x.iterator();
                        }
                    };
                    map.put(num, c50262Jg);
                } else {
                    c50262Jg = c50252Jf.A02;
                }
            }
        }
        return c50262Jg;
    }

    public String A01(String str, int i) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        int iIntValue = Integer.valueOf(i).intValue();
        if (iIntValue == 2) {
            String str2 = A05;
            String str3 = this.A01;
            if (!str2.equals(str3) && !A06.equals(str3)) {
                iIntValue = 3;
            }
        }
        return A00(this, Integer.valueOf(iIntValue)).A00(str);
    }
}
