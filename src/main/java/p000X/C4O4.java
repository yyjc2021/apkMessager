package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: X.4O4, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4O4 implements Iterator, Closeable {
    public static final C4O4 A07 = new C4O4(null, null, null, null, null);
    public int A00;
    public final AbstractC78133k5 A01;
    public final C47o A02;
    public final C4MV A03;
    public final JsonDeserializer A04;
    public final Object A05;
    public final AbstractC38111ku A06;

    public C4O4(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, Object obj) {
        int i;
        this.A06 = abstractC38111ku;
        this.A01 = abstractC78133k5;
        this.A03 = c4mv;
        this.A04 = jsonDeserializer;
        if (obj != null) {
            this.A05 = obj;
        }
        if (abstractC78133k5 == null) {
            i = 0;
        } else {
            C47o c47oA1j = abstractC78133k5.A1j();
            EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
            this.A02 = (enumC39391nPA2C == EnumC39391nP.A06 || enumC39391nPA2C == EnumC39391nP.A05) ? c47oA1j.A01() : c47oA1j;
            i = 2;
        }
        this.A00 = i;
    }

    private boolean A00() {
        EnumC39391nP enumC39391nPA22;
        int i = this.A00;
        if (i != 0) {
            if (i == 1) {
                AbstractC78133k5 abstractC78133k5 = this.A01;
                C47o c47oA1j = abstractC78133k5.A1j();
                C47o c47o = this.A02;
                if (c47oA1j != c47o) {
                    while (true) {
                        EnumC39391nP enumC39391nPA222 = abstractC78133k5.A22();
                        if (enumC39391nPA222 == EnumC39391nP.A01 || enumC39391nPA222 == EnumC39391nP.A02) {
                            if (abstractC78133k5.A1j() == c47o) {
                                abstractC78133k5.A1J();
                                break;
                            }
                        } else if (enumC39391nPA222 == EnumC39391nP.A05 || enumC39391nPA222 == EnumC39391nP.A06) {
                            abstractC78133k5.A2B();
                        } else if (enumC39391nPA222 == null) {
                            break;
                        }
                    }
                }
            } else if (i != 2) {
                return true;
            }
            AbstractC78133k5 abstractC78133k52 = this.A01;
            if (abstractC78133k52 != null) {
                if (abstractC78133k52.A2C() != null || ((enumC39391nPA22 = abstractC78133k52.A22()) != null && enumC39391nPA22 != EnumC39391nP.A01)) {
                    this.A00 = 3;
                    return true;
                }
                this.A00 = 0;
            }
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.A00 != 0) {
            this.A00 = 0;
            AbstractC78133k5 abstractC78133k5 = this.A01;
            if (abstractC78133k5 != null) {
                abstractC78133k5.close();
            }
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        try {
            return A00();
        } catch (C79333mP e) {
            throw new C55168Rbh(e.getMessage(), e);
        } catch (IOException e2) {
            throw new RuntimeException(e2.getMessage(), e2);
        }
    }

    @Override // java.util.Iterator
    public Object next() {
        AbstractC78133k5 abstractC78133k5;
        try {
            int i = this.A00;
            if (i == 0 || ((i == 1 || i == 2) && !A00())) {
                throw new NoSuchElementException();
            }
            try {
                Object objA0P = this.A05;
                if (objA0P == null) {
                    JsonDeserializer jsonDeserializer = this.A04;
                    abstractC78133k5 = this.A01;
                    objA0P = jsonDeserializer.A0P(abstractC78133k5, this.A03);
                } else {
                    JsonDeserializer jsonDeserializer2 = this.A04;
                    abstractC78133k5 = this.A01;
                    jsonDeserializer2.A0R(abstractC78133k5, this.A03, objA0P);
                }
                this.A00 = 2;
                abstractC78133k5.A1J();
                return objA0P;
            } catch (Throwable th) {
                this.A00 = 1;
                this.A01.A1J();
                throw th;
            }
        } catch (C79333mP e) {
            throw new C55168Rbh(e.getMessage(), e);
        } catch (IOException e2) {
            throw new RuntimeException(e2.getMessage(), e2);
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass001.A0p();
    }
}
