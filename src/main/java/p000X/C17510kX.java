package p000X;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import redex.C$StoreFenceHelper;

/* renamed from: X.0kX */
/* loaded from: classes.dex */
public final class C17510kX implements Externalizable {
    public static final long serialVersionUID = 0;
    public long mostSignificantBits = 0;
    public long leastSignificantBits = 0;

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) {
        C24750yX.A0G(objectInput, 0);
        this.mostSignificantBits = objectInput.readLong();
        this.leastSignificantBits = objectInput.readLong();
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        C24750yX.A0G(objectOutput, 0);
        objectOutput.writeLong(this.mostSignificantBits);
        objectOutput.writeLong(this.leastSignificantBits);
    }

    private final Object readResolve() {
        long j = this.mostSignificantBits;
        long j2 = this.leastSignificantBits;
        if (j == 0 && j2 == 0) {
            return C17640kl.A00;
        }
        C17640kl c17640kl = new C17640kl();
        c17640kl.mostSignificantBits = j;
        c17640kl.leastSignificantBits = j2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c17640kl;
    }
}
