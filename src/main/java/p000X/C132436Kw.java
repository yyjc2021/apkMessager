package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.text.Layout;
import android.text.SpannableString;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Kw */
/* loaded from: classes4.dex */
public final class C132436Kw extends AbstractC50896Oga implements Handler.Callback {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C132756Mc A04;
    public InterfaceC164677ma A05;
    public InterfaceC165197nW A06;
    public C51494OuF A07;
    public AbstractC51497OuI A08;
    public AbstractC51497OuI A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public final Handler A0E;
    public final C6KI A0F;
    public final C6KH A0G;
    public final InterfaceC56064RvE A0H;
    public final InterfaceC161247go A0I;

    public C132436Kw(Looper looper, InterfaceC56064RvE interfaceC56064RvE, InterfaceC161247go interfaceC161247go) {
        super(3);
        this.A0I = interfaceC161247go;
        this.A0E = looper == null ? null : new Handler(looper, this);
        this.A0H = interfaceC56064RvE;
        this.A0F = new C6KI(1);
        this.A0G = new C6KH();
        this.A02 = -9223372036854775807L;
        this.A03 = -9223372036854775807L;
        this.A0B = false;
    }

    private long A00() {
        if (this.A01 == -1) {
            return Long.MAX_VALUE;
        }
        AbstractC116205dI.A01(this.A09);
        if (this.A01 < this.A09.Amz()) {
            return this.A09.Amy(this.A01);
        }
        return Long.MAX_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01() {
        boolean z;
        if (this.A0B || AbstractC57752iI.A00(this.A04.A0b, "application/cea-608") || AbstractC57752iI.A00(this.A04.A0b, "application/x-mp4-cea-608")) {
            z = true;
        } else {
            z = false;
            if (AbstractC57752iI.A00(this.A04.A0b, "application/cea-708")) {
            }
        }
        AbstractC116205dI.A08(z, AbstractC10760Rg.A12("Legacy decoding is disabled, can't handle ", this.A04.A0b, " samples (expected ", "application/x-media3-cues", ")."));
    }

    private void A02() {
        AbstractC40221pF abstractC40221pF = C6MG.A02;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        AbstractC116205dI.A06(AnonymousClass001.A1N((this.A03 > (-9223372036854775807L) ? 1 : (this.A03 == (-9223372036854775807L) ? 0 : -1))));
        C6MG c6mg = new C6MG(immutableListM410of);
        Handler handler = this.A0E;
        if (handler != null) {
            AbstractC93734aB.A1I(handler, c6mg, 1);
        } else {
            A06(c6mg);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A03() {
        String str;
        InterfaceC55784RpY c54329R0y;
        InterfaceC165197nW c51492OuD;
        InterfaceC165197nW interfaceC165197nW;
        this.A0D = true;
        InterfaceC56064RvE interfaceC56064RvE = this.A0H;
        C132756Mc c132756Mc = this.A04;
        AbstractC116205dI.A01(c132756Mc);
        C132426Kv c132426Kv = (C132426Kv) interfaceC56064RvE;
        String str2 = c132756Mc.A0b;
        switch (str2.hashCode()) {
            case 930165504:
                str = "application/x-mp4-cea-608";
                if (str2.equals(str)) {
                    int i = c132756Mc.A03;
                    R0q r0q = new R0q();
                    r0q.A0D = new C6OJ();
                    r0q.A0G = AnonymousClass001.A0t();
                    r0q.A0E = new C53724QZl(0, 4);
                    r0q.A04 = 0;
                    r0q.A0C = -9223372036854775807L;
                    r0q.A05 = "application/x-mp4-cea-608".equals(str2) ? 2 : 3;
                    if (i == 1) {
                        r0q.A06 = 0;
                        r0q.A07 = 0;
                        R0q.A02(r0q, 0);
                        R0q.A01(r0q);
                        r0q.A0K = true;
                        r0q.A08 = -9223372036854775807L;
                        interfaceC165197nW = r0q;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c51492OuD = interfaceC165197nW;
                    } else if (i != 2) {
                        if (i == 3) {
                            r0q.A06 = 0;
                        } else if (i != 4) {
                            AbstractC116545dq.A04("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
                            r0q.A06 = 0;
                            r0q.A07 = 0;
                            R0q.A02(r0q, 0);
                            R0q.A01(r0q);
                            r0q.A0K = true;
                            r0q.A08 = -9223372036854775807L;
                            interfaceC165197nW = r0q;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c51492OuD = interfaceC165197nW;
                        } else {
                            r0q.A06 = 1;
                        }
                        r0q.A07 = 1;
                        R0q.A02(r0q, 0);
                        R0q.A01(r0q);
                        r0q.A0K = true;
                        r0q.A08 = -9223372036854775807L;
                        interfaceC165197nW = r0q;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c51492OuD = interfaceC165197nW;
                    } else {
                        r0q.A06 = 1;
                        r0q.A07 = 0;
                        R0q.A02(r0q, 0);
                        R0q.A01(r0q);
                        r0q.A0K = true;
                        r0q.A08 = -9223372036854775807L;
                        interfaceC165197nW = r0q;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c51492OuD = interfaceC165197nW;
                    }
                    this.A06 = c51492OuD;
                    c51492OuD.D2O(super.A02);
                    return;
                }
                if (!"application/x-mp4-vtt".equals(str2)) {
                    throw AnonymousClass001.A0L("Attempted to create decoder for unsupported format");
                }
                c54329R0y = new C54325R0u();
                C51491OuC c51491OuC = new C51491OuC();
                c51491OuC.A00 = c54329R0y;
                interfaceC165197nW = c51491OuC;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51492OuD = interfaceC165197nW;
                this.A06 = c51492OuD;
                c51492OuD.D2O(super.A02);
                return;
            case 1566015601:
                str = "application/cea-608";
                if (str2.equals(str)) {
                }
                if (!"application/x-mp4-vtt".equals(str2)) {
                }
                break;
            case 1668750253:
                if (str2.equals("application/x-subrip")) {
                    if (c132426Kv.A00.sortSubripSubtitles) {
                        c51492OuD = new C51492OuD();
                        this.A06 = c51492OuD;
                        c51492OuD.D2O(super.A02);
                        return;
                    }
                    c54329R0y = new C54329R0y();
                }
                C51491OuC c51491OuC2 = new C51491OuC();
                c51491OuC2.A00 = c54329R0y;
                interfaceC165197nW = c51491OuC2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51492OuD = interfaceC165197nW;
                this.A06 = c51492OuD;
                c51492OuD.D2O(super.A02);
                return;
            default:
                if (!"application/x-mp4-vtt".equals(str2)) {
                }
                break;
        }
    }

    private void A04() {
        this.A07 = null;
        this.A01 = -1;
        AbstractC51497OuI abstractC51497OuI = this.A09;
        if (abstractC51497OuI != null) {
            abstractC51497OuI.A02();
            this.A09 = null;
        }
        AbstractC51497OuI abstractC51497OuI2 = this.A08;
        if (abstractC51497OuI2 != null) {
            abstractC51497OuI2.A02();
            this.A08 = null;
        }
    }

    private void A05() {
        A04();
        InterfaceC165197nW interfaceC165197nW = this.A06;
        AbstractC116205dI.A01(interfaceC165197nW);
        interfaceC165197nW.release();
        this.A06 = null;
        this.A00 = 0;
        A03();
    }

    private void A06(C6MG c6mg) {
        InterfaceC161247go interfaceC161247go = this.A0I;
        ImmutableList immutableList = c6mg.A00;
        C132416Ku c132416Ku = (C132416Ku) interfaceC161247go;
        if (!c132416Ku.A02) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (immutableList != null) {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    CharSequence charSequence = ((C53730QZt) it.next()).A0G;
                    C206429qi c206429qi = new C206429qi();
                    c206429qi.A00 = charSequence;
                    arrayListA0t.add(c206429qi);
                }
            }
            c132416Ku.A00.BDJ().Bz2(arrayListA0t);
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        if (immutableList != null) {
            C4GG it2 = immutableList.iterator();
            while (it2.hasNext()) {
                CharSequence charSequence2 = ((C53730QZt) it2.next()).A0G;
                C206429qi c206429qi2 = new C206429qi();
                c206429qi2.A00 = charSequence2;
                arrayListA0t2.add(c206429qi2);
            }
        }
        c132416Ku.A00.BDJ().Bz2(arrayListA0t2);
    }

    @Override // p000X.AbstractC50896Oga
    public void A0f() {
        this.A04 = null;
        this.A02 = -9223372036854775807L;
        A02();
        this.A03 = -9223372036854775807L;
        if (this.A06 != null) {
            A04();
            InterfaceC165197nW interfaceC165197nW = this.A06;
            AbstractC116205dI.A01(interfaceC165197nW);
            interfaceC165197nW.release();
            this.A06 = null;
            this.A00 = 0;
        }
    }

    @Override // p000X.AbstractC50896Oga
    public void A0g(long j, boolean z) {
        this.A03 = j;
        InterfaceC164677ma interfaceC164677ma = this.A05;
        if (interfaceC164677ma != null) {
            interfaceC164677ma.clear();
        }
        A02();
        this.A0A = false;
        this.A0C = false;
        this.A02 = -9223372036854775807L;
        C132756Mc c132756Mc = this.A04;
        if (c132756Mc == null || AbstractC57752iI.A00(c132756Mc.A0b, "application/x-media3-cues")) {
            return;
        }
        if (this.A00 != 0) {
            A05();
            return;
        }
        A04();
        InterfaceC165197nW interfaceC165197nW = this.A06;
        AbstractC116205dI.A01(interfaceC165197nW);
        interfaceC165197nW.flush();
        interfaceC165197nW.D2O(super.A02);
    }

    @Override // p000X.AbstractC50896Oga
    public void A0i(C132756Mc[] c132756McArr, long j, long j2) {
        C132756Mc c132756Mc = c132756McArr[0];
        this.A04 = c132756Mc;
        if (AbstractC57752iI.A00(c132756Mc.A0b, "application/x-media3-cues")) {
            this.A05 = this.A04.A08 == 1 ? new R02() : new R01();
            return;
        }
        A01();
        if (this.A06 != null) {
            this.A00 = 1;
        } else {
            A03();
        }
    }

    @Override // p000X.InterfaceC56110RwA
    public boolean BX2() {
        return this.A0C;
    }

    @Override // p000X.InterfaceC56110RwA
    public boolean BaO() {
        C132756Mc c132756Mc = this.A04;
        if (c132756Mc != null) {
            if (!AbstractC57752iI.A00(c132756Mc.A0b, "application/x-media3-cues")) {
                if (!this.A0C) {
                    if (this.A0A) {
                        AbstractC51497OuI abstractC51497OuI = this.A09;
                        long j = this.A03;
                        if (abstractC51497OuI != null && abstractC51497OuI.Amz() > 0 && abstractC51497OuI.Amy(abstractC51497OuI.Amz() - 1) > j) {
                            return true;
                        }
                        AbstractC51497OuI abstractC51497OuI2 = this.A08;
                        long j2 = this.A03;
                        if ((abstractC51497OuI2 != null && abstractC51497OuI2.Amz() > 0 && abstractC51497OuI2.Amy(abstractC51497OuI2.Amz() - 1) > j2) || this.A07 == null) {
                            return true;
                        }
                    }
                }
                return false;
            }
            InterfaceC164677ma interfaceC164677ma = this.A05;
            AbstractC116205dI.A01(interfaceC164677ma);
            if (interfaceC164677ma.B1v(this.A03) == Long.MIN_VALUE) {
                try {
                    Bjl();
                    return true;
                } catch (IOException unused) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:373:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x03a1  */
    @Override // p000X.InterfaceC56110RwA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cpp(long j, long j2) {
        boolean z;
        int iB1x;
        long jAmy;
        Handler handler;
        Object qww;
        if (super.A08) {
            long j3 = this.A02;
            if (j3 != -9223372036854775807L && j >= j3) {
                A04();
                this.A0C = true;
            }
        }
        if (this.A0C) {
            return;
        }
        C132756Mc c132756Mc = this.A04;
        AbstractC116205dI.A01(c132756Mc);
        if (!AbstractC57752iI.A00(c132756Mc.A0b, "application/x-media3-cues")) {
            A01();
            this.A03 = j;
            if (this.A08 == null) {
                InterfaceC165197nW interfaceC165197nW = this.A06;
                AbstractC116205dI.A01(interfaceC165197nW);
                interfaceC165197nW.D3D(j);
                try {
                    InterfaceC165197nW interfaceC165197nW2 = this.A06;
                    AbstractC116205dI.A01(interfaceC165197nW2);
                    this.A08 = (AbstractC51497OuI) interfaceC165197nW2.ANp();
                } catch (C51435OtI e) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Subtitle decoding failed. streamFormat=");
                    AbstractC116545dq.A05(RA3.__redex_internal_original_name, AnonymousClass001.A0b(this.A04, sbA0k), e);
                    A02();
                    A05();
                    return;
                }
            }
            if (super.A01 == 2) {
                if (this.A09 != null) {
                    long jA00 = A00();
                    z = false;
                    while (jA00 <= j) {
                        this.A01++;
                        jA00 = A00();
                        z = true;
                    }
                } else {
                    z = false;
                }
                AbstractC51497OuI abstractC51497OuI = this.A08;
                if (abstractC51497OuI != null) {
                    if (abstractC51497OuI.A00(4)) {
                        if (!z) {
                            if (A00() == Long.MAX_VALUE) {
                                if (this.A00 == 2) {
                                    A05();
                                } else {
                                    A04();
                                    this.A0C = true;
                                }
                            }
                        }
                    } else if (((AbstractC51498OuJ) abstractC51497OuI).A00 <= j) {
                        AbstractC51497OuI abstractC51497OuI2 = this.A09;
                        if (abstractC51497OuI2 != null) {
                            abstractC51497OuI2.A02();
                        }
                        this.A01 = abstractC51497OuI.B1x(j);
                        this.A09 = abstractC51497OuI;
                        this.A08 = null;
                    }
                    AbstractC116205dI.A01(this.A09);
                    iB1x = this.A09.B1x(j);
                    if (iB1x != 0) {
                        jAmy = ((AbstractC51498OuJ) this.A09).A00;
                        AbstractC116205dI.A06(AnonymousClass001.A1N((jAmy > (-9223372036854775807L) ? 1 : (jAmy == (-9223372036854775807L) ? 0 : -1))));
                        AbstractC40221pF abstractC40221pF = C6MG.A02;
                        C6MG c6mg = new C6MG(this.A09.AhT(j));
                        handler = this.A0E;
                        if (handler == null) {
                        }
                    }
                } else if (z) {
                    AbstractC116205dI.A01(this.A09);
                    iB1x = this.A09.B1x(j);
                    if (iB1x != 0 || this.A09.Amz() == 0) {
                        jAmy = ((AbstractC51498OuJ) this.A09).A00;
                    } else {
                        jAmy = this.A09.Amy(iB1x == -1 ? r3.Amz() - 1 : iB1x - 1);
                    }
                    AbstractC116205dI.A06(AnonymousClass001.A1N((jAmy > (-9223372036854775807L) ? 1 : (jAmy == (-9223372036854775807L) ? 0 : -1))));
                    AbstractC40221pF abstractC40221pF2 = C6MG.A02;
                    C6MG c6mg2 = new C6MG(this.A09.AhT(j));
                    handler = this.A0E;
                    if (handler == null) {
                        AbstractC93734aB.A1I(handler, c6mg2, 1);
                    } else {
                        A06(c6mg2);
                    }
                }
                if (this.A00 == 2) {
                    return;
                }
                while (!this.A0A) {
                    C51494OuF c51494OuF = this.A07;
                    if (c51494OuF == null) {
                        InterfaceC165197nW interfaceC165197nW3 = this.A06;
                        AbstractC116205dI.A01(interfaceC165197nW3);
                        c51494OuF = (C51494OuF) interfaceC165197nW3.ANj();
                        if (c51494OuF == null) {
                            return;
                        } else {
                            this.A07 = c51494OuF;
                        }
                    }
                    if (this.A00 == 1) {
                        ((AbstractC50902Ogg) c51494OuF).A00 = 4;
                        InterfaceC165197nW interfaceC165197nW4 = this.A06;
                        AbstractC116205dI.A01(interfaceC165197nW4);
                        interfaceC165197nW4.CkW(c51494OuF);
                        this.A07 = null;
                        this.A00 = 2;
                        return;
                    }
                    C6KH c6kh = this.A0G;
                    int iA0Y = A0Y(c51494OuF, c6kh, 0);
                    if (iA0Y == -4) {
                        if (c51494OuF.A00(4)) {
                            this.A0A = true;
                            this.A0D = false;
                        } else {
                            C132756Mc c132756Mc2 = c6kh.A00;
                            if (c132756Mc2 == null) {
                                return;
                            }
                            c51494OuF.A00 = c132756Mc2.A0R;
                            c51494OuF.A02();
                            boolean z2 = this.A0D & (!c51494OuF.A00(1));
                            this.A0D = z2;
                            if (!z2) {
                            }
                        }
                        InterfaceC165197nW interfaceC165197nW5 = this.A06;
                        AbstractC116205dI.A01(interfaceC165197nW5);
                        interfaceC165197nW5.CkW(c51494OuF);
                        this.A07 = null;
                    } else if (iA0Y == -3) {
                        return;
                    }
                }
                return;
            }
            return;
        }
        AbstractC116205dI.A01(this.A05);
        boolean zA5b = false;
        if (!this.A0A) {
            C6KH c6kh2 = this.A0G;
            C6KI c6ki = this.A0F;
            if (A0Y(c6ki, c6kh2, 0) == -4) {
                if (c6ki.A00(4)) {
                    this.A0A = true;
                } else {
                    c6ki.A02();
                    ByteBuffer byteBuffer = c6ki.A01;
                    AbstractC116205dI.A01(byteBuffer);
                    long j4 = c6ki.A00;
                    byte[] bArrArray = byteBuffer.array();
                    int iArrayOffset = byteBuffer.arrayOffset();
                    int iLimit = byteBuffer.limit();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.unmarshall(bArrArray, iArrayOffset, iLimit);
                    parcelObtain.setDataPosition(0);
                    Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                    parcelObtain.recycle();
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
                    AbstractC116205dI.A01(parcelableArrayList);
                    ImmutableList.Builder builder = ImmutableList.builder();
                    for (int i = 0; i < parcelableArrayList.size(); i++) {
                        Object obj = parcelableArrayList.get(i);
                        AbstractC116205dI.A01(obj);
                        Bundle bundle2 = (Bundle) obj;
                        String str = C53730QZt.A0c;
                        C53902QiI c53902QiI = new C53902QiI();
                        CharSequence charSequence = bundle2.getCharSequence(C53730QZt.A0V);
                        if (charSequence != null) {
                            c53902QiI.A0G = charSequence;
                            c53902QiI.A0D = null;
                            ArrayList parcelableArrayList2 = bundle2.getParcelableArrayList(C53730QZt.A0M);
                            if (parcelableArrayList2 != null) {
                                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                                Iterator it = parcelableArrayList2.iterator();
                                while (it.hasNext()) {
                                    Bundle bundle3 = (Bundle) it.next();
                                    int i2 = bundle3.getInt(AbstractC157717aV.A03);
                                    int i3 = bundle3.getInt(AbstractC157717aV.A00);
                                    int i4 = bundle3.getInt(AbstractC157717aV.A01);
                                    int i5 = bundle3.getInt(AbstractC157717aV.A04, -1);
                                    Bundle bundle4 = bundle3.getBundle(AbstractC157717aV.A02);
                                    if (i5 == 1) {
                                        AbstractC116205dI.A01(bundle4);
                                        String string = bundle4.getString(QWW.A03);
                                        AbstractC116205dI.A01(string);
                                        qww = new QWW(string, bundle4.getInt(QWW.A02));
                                    } else if (i5 == 2) {
                                        AbstractC116205dI.A01(bundle4);
                                        qww = new C53684QWr(bundle4.getInt(C53684QWr.A04), bundle4.getInt(C53684QWr.A03), bundle4.getInt(C53684QWr.A05));
                                    } else if (i5 == 3) {
                                        qww = new C52901PvP();
                                    } else if (i5 == 4) {
                                        AbstractC116205dI.A01(bundle4);
                                        String string2 = bundle4.getString(C53426QGv.A01);
                                        AbstractC116205dI.A01(string2);
                                        C53426QGv c53426QGv = new C53426QGv();
                                        c53426QGv.A00 = string2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        qww = c53426QGv;
                                    }
                                    spannableStringValueOf.setSpan(qww, i2, i3, i4);
                                }
                                c53902QiI.A0G = spannableStringValueOf;
                                c53902QiI.A0D = null;
                            }
                        }
                        Layout.Alignment alignment = (Layout.Alignment) bundle2.getSerializable(C53730QZt.A0W);
                        if (alignment != null) {
                            c53902QiI.A0F = alignment;
                        }
                        Layout.Alignment alignment2 = (Layout.Alignment) bundle2.getSerializable(C53730QZt.A0Q);
                        if (alignment2 != null) {
                            c53902QiI.A0E = alignment2;
                        }
                        Bitmap bitmapDecodeByteArray = (Bitmap) bundle2.getParcelable(C53730QZt.A0L);
                        if (bitmapDecodeByteArray != null) {
                            c53902QiI.A0D = bitmapDecodeByteArray;
                            c53902QiI.A0G = null;
                        } else {
                            byte[] byteArray = bundle2.getByteArray(C53730QZt.A0J);
                            if (byteArray != null) {
                                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                                c53902QiI.A0D = bitmapDecodeByteArray;
                                c53902QiI.A0G = null;
                            }
                        }
                        String str2 = C53730QZt.A0N;
                        if (bundle2.containsKey(str2)) {
                            String str3 = C53730QZt.A0P;
                            if (bundle2.containsKey(str3)) {
                                float f = bundle2.getFloat(str2);
                                int i6 = bundle2.getInt(str3);
                                c53902QiI.A01 = f;
                                c53902QiI.A07 = i6;
                            }
                        }
                        String str4 = C53730QZt.A0O;
                        if (bundle2.containsKey(str4)) {
                            c53902QiI.A06 = bundle2.getInt(str4);
                        }
                        String str5 = C53730QZt.A0R;
                        if (bundle2.containsKey(str5)) {
                            c53902QiI.A02 = bundle2.getFloat(str5);
                        }
                        String str6 = C53730QZt.A0S;
                        if (bundle2.containsKey(str6)) {
                            c53902QiI.A08 = bundle2.getInt(str6);
                        }
                        String str7 = C53730QZt.A0X;
                        if (bundle2.containsKey(str7)) {
                            String str8 = C53730QZt.A0Y;
                            if (bundle2.containsKey(str8)) {
                                float f2 = bundle2.getFloat(str7);
                                int i7 = bundle2.getInt(str8);
                                c53902QiI.A05 = f2;
                                c53902QiI.A09 = i7;
                            }
                        }
                        String str9 = C53730QZt.A0U;
                        if (bundle2.containsKey(str9)) {
                            c53902QiI.A04 = bundle2.getFloat(str9);
                        }
                        String str10 = C53730QZt.A0K;
                        if (bundle2.containsKey(str10)) {
                            c53902QiI.A00 = bundle2.getFloat(str10);
                        }
                        String str11 = C53730QZt.A0a;
                        if (bundle2.containsKey(str11)) {
                            c53902QiI.A0B = bundle2.getInt(str11);
                            c53902QiI.A0H = true;
                        }
                        if (!bundle2.getBoolean(C53730QZt.A0b, false)) {
                            c53902QiI.A0H = false;
                        }
                        String str12 = C53730QZt.A0Z;
                        if (bundle2.containsKey(str12)) {
                            c53902QiI.A0A = bundle2.getInt(str12);
                        }
                        String str13 = C53730QZt.A0T;
                        if (bundle2.containsKey(str13)) {
                            c53902QiI.A03 = bundle2.getFloat(str13);
                        }
                        String str14 = C53730QZt.A0c;
                        if (bundle2.containsKey(str14)) {
                            c53902QiI.A0C = bundle2.getInt(str14);
                        }
                        builder.add((Object) c53902QiI.A01());
                    }
                    QJT qjt = new QJT(builder.build(), j4, bundle.getLong("d"));
                    c6ki.A01();
                    zA5b = this.A05.A5b(qjt, j);
                }
            }
        }
        long jB1v = this.A05.B1v(this.A03);
        if (jB1v == Long.MIN_VALUE && this.A0A && !zA5b) {
            this.A0C = true;
        }
        if ((jB1v != Long.MIN_VALUE && jB1v <= j) || zA5b) {
            ImmutableList immutableListAhU = this.A05.AhU(j);
            long jB7E = this.A05.B7E(j);
            AbstractC40221pF abstractC40221pF3 = C6MG.A02;
            AbstractC116205dI.A06(AnonymousClass001.A1N((jB7E > (-9223372036854775807L) ? 1 : (jB7E == (-9223372036854775807L) ? 0 : -1))));
            C6MG c6mg3 = new C6MG(immutableListAhU);
            Handler handler2 = this.A0E;
            if (handler2 != null) {
                AbstractC93734aB.A1I(handler2, c6mg3, 1);
            } else {
                A06(c6mg3);
            }
            this.A05.AOa(jB7E);
        }
        this.A03 = j;
    }

    @Override // p000X.InterfaceC55898Rs0
    public int DED(C132756Mc c132756Mc) {
        int i;
        String str = c132756Mc.A0b;
        if (AbstractC57752iI.A00(str, "application/x-media3-cues") || this.A0H.DEF(c132756Mc)) {
            i = 2;
            if (c132756Mc.A07 == 0) {
                i = 4;
            }
        } else {
            i = 0;
            if (AbstractC116985ea.A08(str)) {
                i = 1;
            }
        }
        return i | 0 | 128;
    }

    @Override // p000X.InterfaceC56110RwA, p000X.InterfaceC55898Rs0
    public String getName() {
        return RA3.__redex_internal_original_name;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        A06((C6MG) message.obj);
        return true;
    }
}
