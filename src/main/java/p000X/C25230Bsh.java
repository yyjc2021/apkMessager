package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ClickableSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bsh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25230Bsh extends C1H4 {
    public FbUserSession A00;
    public C23901BQe A01;
    public C27446CvF A02;
    public MigColorScheme A03;

    private final InterfaceC163557ke A05(Context context, ClickableSpan clickableSpan, InterfaceC881248q interfaceC881248q, int i, int i2) {
        SpannableString spannableStringA00 = D0T.A00(context, clickableSpan, interfaceC881248q, i, i2);
        int i3 = D9Y.A00;
        int i4 = D9Y.A01;
        LightColorScheme.A00();
        C24750yX.A0G(spannableStringA00, 0);
        MigColorScheme migColorScheme = this.A03;
        C24750yX.A0G(migColorScheme, 0);
        return D9Y.A01(migColorScheme, spannableStringA00, i4, i3, i4);
    }

    public static final C27378Ctr A06(E7D e7d, String str, String str2, Function0 function0, boolean z) {
        C27858DAo c27858DAoA00 = C27858DAo.A00();
        c27858DAoA00.A09(str);
        if (str2 != null) {
            c27858DAoA00.A05 = str2;
        }
        if (function0 != null) {
            c27858DAoA00.A07(DRS.A00(function0, 94), "android.widget.Button");
        }
        if (z) {
            c27858DAoA00.A04 = CJ8.DESTRUCTIVE;
        }
        if (e7d != null) {
            c27858DAoA00.A00 = e7d;
        }
        return c27858DAoA00.A05();
    }

    public static C22580Anz A07(Object obj, int i) {
        return new C22580Anz(obj, new C29686Dwf(obj, i), 15);
    }

    public static final String A08(InterfaceC881248q interfaceC881248q, CPS cps) {
        int i;
        if (cps instanceof C27) {
            return ((C27) cps).A00;
        }
        if (cps instanceof C29) {
            i = 2132022181;
        } else {
            if (!(cps instanceof C28)) {
                return "";
            }
            i = 2132022180;
        }
        return AbstractC480029j.A08(interfaceC881248q, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [X.E7D, kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r5v19 */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        Context contextA00;
        int i;
        int i2;
        int i3;
        InterfaceC163557ke interfaceC163557keA05;
        String strA08;
        int i4;
        String strA082;
        int i5;
        String strA09;
        C23901BQe c23901BQe;
        C23901BQe c23901BQe2;
        boolean z2;
        ?? r5;
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, this.A03);
        C272118f.A01(68228);
        C24750yX.A0G(this.A00, 0);
        if (C469524r.A00()) {
            z = C18N.A1X(C1CO.A08(), 2342158735829575723L);
        }
        C23901BQe c23901BQe3 = this.A01;
        if (c23901BQe3.A04) {
            int iA04 = AbstractC93754aD.A0O().A04(EnumC34131dQ.A1h);
            int iCsG = this.A03.CsG(EnumC45781zm.A0F);
            Drawable drawable = C41681s6.A00(c41681s6).getDrawable(iA04);
            C24750yX.A0F(drawable);
            C5D0 c5d0A00 = C158027b5.A00(drawable, "", iCsG, iA04);
            C27858DAo c27858DAoA00 = C27858DAo.A00();
            C27858DAo.A03(c27858DAoA00, c479229a, 2132022152);
            c27858DAoA00.A00 = c5d0A00;
            C27858DAo.A01(dbbA00, c27858DAoA00);
            dbbA00.A0B();
        } else {
            if (c23901BQe3.A09) {
                DBB.A08(dbbA00, A05(AbstractC480329m.A00(c479229a), A07(this, 1), c479229a, 2132022143, 2132022174));
            }
            if (!z || this.A01.A0C) {
                C23901BQe c23901BQe4 = this.A01;
                if (!c23901BQe4.A0B) {
                    boolean z3 = c23901BQe4.A0C;
                    if (z3 && c23901BQe4.A09) {
                        dbbA00.A0F(A06(null, AbstractC480029j.A08(c479229a, 2132031740), null, C29686Dwf.A01(this, 20), false));
                        contextA00 = AbstractC480329m.A00(c479229a);
                        i = 2132022145;
                        i2 = 2132022198;
                        i3 = 10;
                    } else {
                        dbbA00.A0F(A06(null, AbstractC480029j.A08(c479229a, 2132022218), null, C29686Dwf.A01(this, 21), false));
                        contextA00 = AbstractC480329m.A00(c479229a);
                        i = 2132022199;
                        i2 = 2132022198;
                        i3 = 19;
                    }
                    DBB.A08(dbbA00, A05(contextA00, A07(this, i3), c479229a, i, i2));
                    if (z3) {
                        dbbA00.A0B();
                    }
                }
                if (z) {
                    if (this.A01.A0C) {
                        if (this.A01.A0C) {
                            dbbA00.A0D(2132022118);
                        }
                    }
                    C23901BQe c23901BQe5 = this.A01;
                    if (c23901BQe5.A0C) {
                        if (c23901BQe5.A0H && c23901BQe5.A0G && c23901BQe5.A0B) {
                            r5 = 0;
                            dbbA00.A0F(A06(null, AbstractC480029j.A08(c479229a, 2132022165), AbstractC22355AkG.A0t(c479229a, c23901BQe5.A00, 2132022164), C29686Dwf.A01(this, 3), false));
                        } else {
                            r5 = 0;
                            dbbA00.A0F(A06(null, AbstractC480029j.A08(c479229a, 2132022171), A08(c479229a, c23901BQe5.A02), null, false));
                        }
                        dbbA00.A0F(A06(r5, AbstractC480029j.A08(c479229a, 2132022153), A08(c479229a, c23901BQe5.A01), r5, false));
                        DBB.A08(dbbA00, A05(AbstractC480329m.A00(c479229a), A07(this, 2), c479229a, 2132022161, 2132022179));
                        if (c23901BQe5.A0B || !c23901BQe5.A09) {
                            dbbA00.A0B();
                        }
                    }
                    if (z) {
                        dbbA00.A0D(2132022175);
                        String strA083 = AbstractC480029j.A08(c479229a, 2132022213);
                        C29686Dwf c29686DwfA01 = C29686Dwf.A01(this, 18);
                        int iA042 = AbstractC93754aD.A0O().A04(EnumC34131dQ.A03);
                        MigColorScheme migColorScheme = this.A03;
                        dbbA00.A0F(A06(AbstractC27714D0z.A01("", iA042, migColorScheme.BHB(), migColorScheme.BCT()), strA083, null, c29686DwfA01, false));
                        String strA084 = AbstractC480029j.A08(c479229a, this.A01.A0C ? 2132022215 : 2132022214);
                        int i6 = D9Y.A00;
                        int i7 = D9Y.A01;
                        LightColorScheme.A00();
                        MigColorScheme migColorScheme2 = this.A03;
                        C24750yX.A0G(migColorScheme2, 0);
                        interfaceC163557keA05 = D9Y.A01(migColorScheme2, strA084, i7, i6, i7);
                    } else {
                        C23901BQe c23901BQe6 = this.A01;
                        if (c23901BQe6.A0B) {
                            dbbA00.A0D(2132022190);
                            if (c23901BQe6.A0F) {
                                String strA085 = AbstractC480029j.A08(c479229a, 2132022195);
                                C53072Yi c53072Yi = c23901BQe6.A03;
                                if (c53072Yi != null) {
                                    C53072Yi c53072Yi2 = C53072Yi.A01;
                                    String str = c53072Yi.A00;
                                    if (str == null) {
                                        AnonymousClass066.A00(str);
                                        throw C0RU.createAndThrow();
                                    }
                                    strA09 = AbstractC480029j.A09(c479229a, str, 2132022196);
                                } else {
                                    strA09 = null;
                                }
                                DBB.A06(dbbA00, DRS.A00(C29686Dwf.A01(this, 13), 95), strA09 != null ? strA09 : "", strA085, c23901BQe6.A05);
                            }
                            if (this.A01.A0I) {
                                dbbA00.A0F(A06(null, AbstractC480029j.A08(c479229a, 2132022191), null, C29690Dwj.A01(this, 46), false));
                            }
                            if (this.A01.A07) {
                                strA08 = AbstractC480029j.A08(c479229a, 2132022194);
                                i4 = 8;
                            } else {
                                strA08 = AbstractC480029j.A08(c479229a, 2132022187);
                                i4 = 9;
                            }
                            dbbA00.A0F(A06(null, strA08, null, C29686Dwf.A01(this, i4), false));
                            if (this.A01.A0A) {
                                strA082 = AbstractC480029j.A08(c479229a, 2132022147);
                                i5 = 6;
                            } else {
                                strA082 = AbstractC480029j.A08(c479229a, 2132022189);
                                i5 = 7;
                            }
                            dbbA00.A0F(A06(null, strA082, null, C29686Dwf.A01(this, i5), false));
                            C23901BQe c23901BQe7 = this.A01;
                            if (c23901BQe7.A0D) {
                                DBB.A06(dbbA00, DRS.A00(C29690Dwj.A01(this, 43), 95), "", AbstractC480029j.A08(c479229a, 2132022193), c23901BQe7.A06);
                            }
                            if (c23901BQe6.A0O) {
                                dbbA00.A0F(A06(null, AbstractC480029j.A08(c479229a, 2132022188), null, C29686Dwf.A01(this, 14), false));
                            }
                            if (c23901BQe6.A09) {
                                boolean z4 = c23901BQe6.A07;
                                Context contextA002 = AbstractC480329m.A00(c479229a);
                                int i8 = 2132022144;
                                int i9 = 16;
                                if (z4) {
                                    i8 = 2132022146;
                                    i9 = 15;
                                }
                                DBB.A08(dbbA00, A05(contextA002, A07(this, i9), c479229a, i8, 2132022174));
                            } else {
                                DBB.A08(dbbA00, A05(AbstractC480329m.A00(c479229a), A07(this, 17), c479229a, 2132022192, 2132022174));
                                dbbA00.A0B();
                            }
                        }
                        C23901BQe c23901BQe8 = this.A01;
                        if (c23901BQe8.A0C && !c23901BQe8.A09) {
                            if (c23901BQe8.A0B) {
                                dbbA00.A0D(2132022175);
                                dbbA00.A0F(A06(null, AbstractC480029j.A08(c479229a, 2132022197), null, C29690Dwj.A01(this, 49), true));
                                interfaceC163557keA05 = A05(AbstractC480329m.A00(c479229a), new C22580Anz(this, C29690Dwj.A01(this, 47), 15), c479229a, this.A01.A0J ? 2132022177 : 2132022176, 2132022174);
                            } else {
                                interfaceC163557keA05 = A05(AbstractC480329m.A00(c479229a), new C22580Anz(this, C29690Dwj.A01(this, 48), 15), c479229a, 2132022158, 2132022174);
                                dbbA00.A0D(2132022175);
                                dbbA00.A0F(A06(null, AbstractC480029j.A08(c479229a, 2132022160), null, C29686Dwf.A01(this, 0), true));
                            }
                        }
                        c23901BQe = this.A01;
                        if (c23901BQe.A0K && !(z2 = c23901BQe.A0B)) {
                            dbbA00.A0B();
                            boolean z5 = c23901BQe.A0J;
                            dbbA00.A0D(z5 ? 2132022173 : 2132022172);
                            if (!z2) {
                                int i10 = z5 ? 2132025800 : 2132025799;
                                DBB.A06(dbbA00, DRS.A00(C29690Dwj.A01(this, 45), 95), "", AbstractC480029j.A08(c479229a, 2132025806), c23901BQe.A0L);
                                String strA086 = AbstractC480029j.A08(c479229a, i10);
                                int i11 = D9Y.A00;
                                int i12 = D9Y.A01;
                                LightColorScheme.A00();
                                MigColorScheme migColorScheme3 = this.A03;
                                C24750yX.A0G(migColorScheme3, 0);
                                DBB.A07(dbbA00, migColorScheme3, strA086, i12, i11);
                            }
                        }
                        c23901BQe2 = this.A01;
                        if (c23901BQe2.A0M) {
                            MigColorScheme migColorScheme4 = this.A03;
                            boolean z6 = c23901BQe2.A0N;
                            C29686Dwf c29686DwfA012 = C29686Dwf.A01(this, 4);
                            C29686Dwf c29686DwfA013 = C29686Dwf.A01(this, 5);
                            C24750yX.A0G(migColorScheme4, 3);
                            int i13 = z6 ? 2132026887 : 2132026888;
                            C27858DAo c27858DAoA002 = C27858DAo.A00();
                            C27858DAo.A03(c27858DAoA002, c479229a, i13);
                            C27858DAo.A04(c27858DAoA002, c29686DwfA012, 59);
                            if (z6) {
                                c27858DAoA002.A04 = CJ8.DESTRUCTIVE;
                            }
                            AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(AbstractC480329m.A00(c479229a), DFG.A00(c29686DwfA013, 112), migColorScheme4, AbstractC165627oS.A0p());
                            C27858DAo.A01(dbbA00, c27858DAoA002);
                            SpannableString spannableStringA00 = D0T.A00(AbstractC480329m.A00(c479229a), abstractC30254EFdA0h, c479229a, 2132026886, 2132024630);
                            DBB.A07(dbbA00, migColorScheme4, spannableStringA00, AbstractC22355AkG.A03(spannableStringA00, 0), D9Y.A00);
                            dbbA00.A0A();
                        }
                    }
                    DBB.A08(dbbA00, interfaceC163557keA05);
                    c23901BQe = this.A01;
                    if (c23901BQe.A0K) {
                        dbbA00.A0B();
                        boolean z52 = c23901BQe.A0J;
                        dbbA00.A0D(z52 ? 2132022173 : 2132022172);
                        if (!z2) {
                        }
                    }
                    c23901BQe2 = this.A01;
                    if (c23901BQe2.A0M) {
                    }
                }
            }
        }
        return dbbA00.A0A();
    }
}
