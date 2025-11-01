package p000X;

import com.meta.wearable.comms.calling.hera.engine.base.Any;
import java.io.IOException;

/* renamed from: X.OnL */
/* loaded from: classes10.dex */
public final class C51218OnL {
    public final AbstractC51181Om7 A00;
    public final String A01;

    public C51218OnL(AbstractC51181Om7 abstractC51181Om7, String str) {
        C24750yX.A0G(abstractC51181Om7, 2);
        this.A01 = str;
        this.A00 = abstractC51181Om7;
    }

    public static C51218OnL A00(AbstractC51181Om7 abstractC51181Om7, String str) {
        return new C51218OnL(abstractC51181Om7, str);
    }

    public final Any A01(AbstractC51181Om7 abstractC51181Om7) {
        C51217OnK c51217OnKNewBuilder = Any.newBuilder();
        String str = this.A01;
        Any any = (Any) AbstractC51198OmT.A00(c51217OnKNewBuilder);
        any.bitField0_ |= 1;
        any.type_ = str;
        try {
            int serializedSize = abstractC51181Om7.getSerializedSize();
            AbstractC51192OmL abstractC51192OmL = AbstractC51192OmL.A00;
            byte[] bArr = new byte[serializedSize];
            C51204Omd c51204Omd = new C51204Omd(bArr, serializedSize);
            abstractC51181Om7.writeTo(c51204Omd);
            if (c51204Omd.A01 - c51204Omd.A00 != 0) {
                throw AnonymousClass001.A0P("Did not write as much data as expected.");
            }
            C51193OmM c51193OmM = new C51193OmM(bArr);
            Any any2 = (Any) AbstractC51198OmT.A00(c51217OnKNewBuilder);
            any2.bitField0_ |= 2;
            any2.value_ = c51193OmM;
            return (Any) c51217OnKNewBuilder.A01();
        } catch (IOException e) {
            throw AbstractC50865Og0.A0p(abstractC51181Om7, "ByteString", e);
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C51218OnL) {
                C51218OnL c51218OnL = (C51218OnL) obj;
                if (!C24750yX.areEqual(this.A01, c51218OnL.A01) || !C24750yX.areEqual(this.A00, c51218OnL.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MessageDescription(type=");
        sbA0k.append(this.A01);
        sbA0k.append(", message=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
