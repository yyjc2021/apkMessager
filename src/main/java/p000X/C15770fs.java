package p000X;

import android.os.Message;
import android.os.Parcel;
import java.lang.reflect.Field;

/* renamed from: X.0fs */
/* loaded from: classes.dex */
public final class C15770fs extends AbstractC15740fp implements InterfaceC15730fo {
    public static Class A04;
    public static Field A05;
    public static Field A06;
    public static Field A07;
    public static Field A08;
    public static boolean A09;
    public static boolean A0A;
    public static final C09990Nr A0B = C09990Nr.A00("PauseActivityInfo");
    public int A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.AbstractC15740fp
    public boolean A04(Message message) {
        return A01(message, null);
    }

    @Override // p000X.AbstractC15740fp
    public boolean A06(Parcel parcel) {
        if (!A00()) {
            return false;
        }
        try {
            this.A02 = AnonymousClass001.A1N(parcel.readInt());
            this.A03 = AnonymousClass001.A1N(parcel.readInt());
            this.A00 = parcel.readInt();
            this.A01 = AnonymousClass001.A1N(parcel.readInt());
            return true;
        } catch (Exception e) {
            A0B.A05("Failed to parse on paise data because the form was different than expected", e);
            return false;
        }
    }

    @Override // p000X.AbstractC15740fp
    public boolean A07(Object obj) {
        Class cls;
        C09990Nr c09990Nr;
        Object[] objArr;
        String str;
        if (A00() && (cls = A04) != null) {
            if (obj == null) {
                c09990Nr = AbstractC15740fp.A0J;
                objArr = new Object[]{this.A0D.friendlyName, cls};
                str = "Not activityLifecycleItem item found for %s so it is definitely not of type %s.";
            } else {
                Class<?> cls2 = obj.getClass();
                if (cls.isAssignableFrom(cls2)) {
                    Field field = A07;
                    Field field2 = A08;
                    Field field3 = A05;
                    Field field4 = A06;
                    if (field == null || field2 == null || field3 == null || field4 == null) {
                        C09990Nr.A02(A0B, "Failed to parse on pause since we are missing some needed fields");
                        return false;
                    }
                    try {
                        this.A02 = field.getBoolean(obj);
                        this.A03 = field2.getBoolean(obj);
                        this.A00 = field3.getInt(obj);
                        this.A01 = field4.getBoolean(obj);
                        return true;
                    } catch (ClassCastException | IllegalAccessException e) {
                        A0B.A05("Failed to get on pause info from client transaction.", e);
                        return false;
                    }
                }
                c09990Nr = AbstractC15740fp.A0J;
                objArr = new Object[]{this.A0D.friendlyName, cls2, cls};
                str = "Cannot parse ClientTransaction %s because the ActivityLifecycleItem class is %s when it should be assignable from %s.";
            }
            c09990Nr.A08(str, objArr);
        }
        return false;
    }

    private boolean A00() {
        boolean z;
        C17140ji c17140ji = this.A0G;
        if (A0A) {
            z = !A09;
        } else {
            try {
                EnumC17120jf enumC17120jf = EnumC17120jf.A00;
                Class clsA0J = c17140ji.A0J(enumC17120jf, "android.app.servertransaction.PauseActivityItem");
                A04 = clsA0J;
                Class cls = Boolean.TYPE;
                A07 = AnonymousClass002.A0C(enumC17120jf, clsA0J, cls, "mFinished");
                A08 = AnonymousClass002.A0C(enumC17120jf, clsA0J, cls, "mUserLeaving");
                A05 = AnonymousClass002.A0C(enumC17120jf, clsA0J, Integer.TYPE, "mConfigChanges");
                A06 = AnonymousClass002.A0C(enumC17120jf, clsA0J, Boolean.TYPE, "mDontReport");
                z = true;
            } catch (Exception e) {
                A0B.A0C(e, "Could not get Pause Activity ClientTransaction code", new Object[0]);
                z = false;
            }
            A09 = !z;
            A0A = true;
        }
        return z;
    }

    @Override // p000X.AbstractC15740fp
    public void A03(StringBuilder sb) {
        if (!this.A0A) {
            sb.append("Not yet parsed");
            return;
        }
        sb.append(" finished: ");
        sb.append(this.A02);
        sb.append(" userLeaving: ");
        sb.append(this.A03);
        sb.append(" config: ");
        sb.append(this.A00);
        sb.append(" dontReport: ");
        sb.append(this.A01);
    }

    private boolean A01(Message message, AbstractC15860g4 abstractC15860g4) {
        int iA01;
        if (!A00()) {
            return false;
        }
        boolean zA1P = AnonymousClass001.A1P(message.what, 102);
        int iA012 = message.arg1;
        if (abstractC15860g4 != null) {
            try {
                iA012 = abstractC15860g4.A01(1);
            } catch (C17860lA e) {
                AbstractC15890g7.A00.A0A(e, "Could not get SomeArgs int arg at %d. Returning default %d.", AnonymousClass001.A1a(1, iA012));
            }
            iA01 = message.arg2;
            try {
                iA01 = abstractC15860g4.A01(2);
            } catch (C17860lA e2) {
                AbstractC15890g7.A00.A0A(e2, "Could not get SomeArgs int arg at %d. Returning default %d.", AnonymousClass001.A1a(2, iA01));
            }
        } else {
            iA01 = message.arg2;
        }
        this.A02 = zA1P;
        this.A03 = AnonymousClass001.A1N(iA012 & 1);
        this.A00 = iA01;
        this.A01 = (iA012 & 2) != 0;
        return true;
    }

    @Override // p000X.AbstractC15740fp
    public boolean A05(Message message, AbstractC15860g4 abstractC15860g4) {
        return A01(message, abstractC15860g4);
    }
}
