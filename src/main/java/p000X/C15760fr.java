package p000X;

import android.os.Message;
import android.os.Parcel;
import java.lang.ref.WeakReference;

/* renamed from: X.0fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15760fr extends AbstractC15740fp implements InterfaceC15730fo {
    public static final C09990Nr A0C = C09990Nr.A00("DefaultFoundActivityLifecycleInfo");
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public AbstractC15500fO A05;
    public Object A06;
    public Object A07;
    public WeakReference A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    @Override // p000X.AbstractC15740fp
    public boolean A05(Message message, AbstractC15860g4 abstractC15860g4) {
        boolean z = true;
        try {
            this.A07 = abstractC15860g4.A02();
            this.A03 = abstractC15860g4.A01(1);
            this.A04 = abstractC15860g4.A01(2);
        } catch (C17860lA e) {
            A0C.A04("Could not parse the given SomeArgs SomeArgs", e);
            this.A07 = null;
            z = false;
        }
        this.A02 = message.what;
        this.A06 = message.obj;
        this.A00 = message.arg1;
        this.A01 = message.arg2;
        this.A09 = z;
        this.A0B = z;
        return z;
    }

    @Override // p000X.AbstractC15740fp
    public void A03(StringBuilder sb) {
        String str;
        sb.append(" Code: ");
        sb.append(this.A05.A01());
        sb.append(" from ");
        if (this.A09) {
            sb.append("Message: [");
            sb.append("");
            sb.append(" what");
            sb.append(this.A02);
            sb.append("");
            sb.append(" obj");
            Object obj = this.A06;
            sb.append(obj != null ? AnonymousClass001.A0Y(obj) : "Null");
            sb.append("");
            sb.append(" arg 1: ");
            sb.append(this.A00);
            sb.append("");
            sb.append(" arg 2: ");
            sb.append(this.A01);
            sb.append("");
            str = "]";
            sb.append("]");
            if (!this.A0B) {
                return;
            }
            sb.append("");
            sb.append(" And Also ");
            sb.append("");
            AnonymousClass001.A1F("Message Like: [", "", " obj", sb);
            Object obj2 = this.A07;
            AnonymousClass001.A1F(obj2 != null ? AnonymousClass001.A0Y(obj2) : "Null", "", " arg 1: ", sb);
            sb.append(this.A03);
            sb.append("");
            sb.append(" arg 2: ");
            sb.append(this.A04);
            sb.append("");
        } else {
            str = this.A0A ? "parcel" : "unknown or defaults";
        }
        sb.append(str);
    }

    @Override // p000X.AbstractC15740fp
    public boolean A04(Message message) {
        this.A02 = message.what;
        this.A06 = message.obj;
        this.A00 = message.arg1;
        this.A01 = message.arg2;
        this.A09 = true;
        return true;
    }

    @Override // p000X.AbstractC15740fp
    public boolean A06(Parcel parcel) {
        this.A08 = new WeakReference(parcel);
        this.A0A = true;
        return true;
    }

    @Override // p000X.AbstractC15740fp
    public boolean A07(Object obj) {
        return true;
    }
}
