package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import redex.C$StoreFenceHelper;

/* renamed from: X.N3x, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48414N3x {
    public C0SJ A00;
    public C0SJ A01;
    public C0SJ A02;

    private Class A00(Class cls) throws ClassNotFoundException {
        C0SJ c0sj = this.A00;
        String name = cls.getName();
        Class cls2 = (Class) c0sj.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        c0sj.put(name, cls3);
        return cls3;
    }

    private LMN A03() {
        LMN lmn = (LMN) this;
        Parcel parcel = lmn.A05;
        int iDataPosition = parcel.dataPosition();
        int i = lmn.A03;
        if (i == lmn.A04) {
            i = lmn.A01;
        }
        String strA0Z = AbstractC10760Rg.A0Z(lmn.A07, "  ");
        C0SJ c0sj = ((AbstractC48414N3x) lmn).A01;
        C0SJ c0sj2 = ((AbstractC48414N3x) lmn).A02;
        C0SJ c0sj3 = ((AbstractC48414N3x) lmn).A00;
        LMN lmn2 = new LMN();
        ((AbstractC48414N3x) lmn2).A01 = c0sj;
        ((AbstractC48414N3x) lmn2).A02 = c0sj2;
        ((AbstractC48414N3x) lmn2).A00 = c0sj3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lmn2.A06 = new SparseIntArray();
        lmn2.A00 = -1;
        lmn2.A02 = -1;
        lmn2.A05 = parcel;
        lmn2.A04 = iDataPosition;
        lmn2.A01 = i;
        lmn2.A03 = iDataPosition;
        lmn2.A07 = strA0Z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lmn2;
    }

    public int A01(int i, int i2) {
        return A09(i2) ? ((LMN) this).A05.readInt() : i;
    }

    public Parcelable A02(Parcelable parcelable, int i) {
        if (!A09(i)) {
            return parcelable;
        }
        LMN lmn = (LMN) this;
        return C18O.A07(lmn.A05, lmn.getClass());
    }

    public ORA A04() throws Throwable {
        String string = ((LMN) this).A05.readString();
        if (string == null) {
            return null;
        }
        LMN lmnA03 = A03();
        try {
            C0SJ c0sj = this.A01;
            Method declaredMethod = (Method) c0sj.get(string);
            if (declaredMethod == null) {
                declaredMethod = Class.forName(string, false, AbstractC48414N3x.class.getClassLoader()).getDeclaredMethod("read", AbstractC48414N3x.class);
                c0sj.put(string, declaredMethod);
            }
            return (ORA) declaredMethod.invoke(null, lmnA03);
        } catch (ClassNotFoundException e) {
            throw AnonymousClass001.A0U(e);
        } catch (IllegalAccessException e2) {
            throw AnonymousClass001.A0U(e2);
        } catch (NoSuchMethodException e3) {
            throw AnonymousClass001.A0U(e3);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if ((cause instanceof RuntimeException) || (cause instanceof Error)) {
                throw cause;
            }
            throw AnonymousClass001.A0U(e4);
        }
    }

    public void A05(int i) {
        LMN lmn = (LMN) this;
        int i2 = lmn.A00;
        if (i2 >= 0) {
            int i3 = lmn.A06.get(i2);
            Parcel parcel = lmn.A05;
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i3);
            parcel.writeInt(iDataPosition - i3);
            parcel.setDataPosition(iDataPosition);
        }
        lmn.A00 = i;
        lmn.A06.put(i, lmn.A05.dataPosition());
        lmn.A05.writeInt(0);
        lmn.A05.writeInt(i);
    }

    public void A06(int i, int i2) {
        A05(i2);
        ((LMN) this).A05.writeInt(i);
    }

    public void A07(Parcelable parcelable, int i) {
        A05(i);
        ((LMN) this).A05.writeParcelable(parcelable, 0);
    }

    public void A08(ORA ora) throws Throwable {
        if (ora == null) {
            ((LMN) this).A05.writeString(null);
            return;
        }
        try {
            Class<?> cls = ora.getClass();
            ((LMN) this).A05.writeString(A00(cls).getName());
            LMN lmnA03 = A03();
            try {
                C0SJ c0sj = this.A02;
                String name = cls.getName();
                Method declaredMethod = (Method) c0sj.get(name);
                if (declaredMethod == null) {
                    declaredMethod = A00(cls).getDeclaredMethod("write", cls, AbstractC48414N3x.class);
                    c0sj.put(name, declaredMethod);
                }
                declaredMethod.invoke(null, ora, lmnA03);
                int i = lmnA03.A00;
                if (i >= 0) {
                    int i2 = lmnA03.A06.get(i);
                    Parcel parcel = lmnA03.A05;
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw AnonymousClass001.A0U(e);
            } catch (IllegalAccessException e2) {
                throw AnonymousClass001.A0U(e2);
            } catch (NoSuchMethodException e3) {
                throw AnonymousClass001.A0U(e3);
            } catch (InvocationTargetException e4) {
                Throwable cause = e4.getCause();
                if (!(cause instanceof RuntimeException) && !(cause instanceof Error)) {
                    throw AnonymousClass001.A0U(e4);
                }
            }
        } catch (ClassNotFoundException e5) {
            throw C18N.A0r(AbstractC10760Rg.A0Z(AnonymousClass001.A0X(ora), " does not have a Parcelizer"), e5);
        }
    }

    public boolean A09(int i) {
        LMN lmn = (LMN) this;
        while (true) {
            int i2 = lmn.A03;
            int i3 = lmn.A01;
            int i4 = lmn.A02;
            if (i2 >= i3) {
                return i4 == i;
            }
            if (i4 == i) {
                return true;
            }
            if (String.valueOf(i4).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            Parcel parcel = lmn.A05;
            parcel.setDataPosition(i2);
            int i5 = parcel.readInt();
            lmn.A02 = parcel.readInt();
            lmn.A03 += i5;
        }
    }
}
