package p000X;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0lz */
/* loaded from: classes.dex */
public final class C18300lz implements Externalizable {
    public static final long serialVersionUID = 0;
    public Map map;

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        C24750yX.A0G(objectInput, 0);
        byte b = objectInput.readByte();
        if (b != 0) {
            throw new InvalidObjectException(AbstractC10760Rg.A0V("Unsupported flags value: ", b));
        }
        int i = objectInput.readInt();
        if (i < 0) {
            throw new InvalidObjectException(AbstractC10760Rg.A0R("Illegal size value: ", '.', i));
        }
        C0GK c0gk = new C0GK(i);
        for (int i2 = 0; i2 < i; i2++) {
            c0gk.put(objectInput.readObject(), objectInput.readObject());
        }
        this.map = c0gk.A06();
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        C24750yX.A0G(objectOutput, 0);
        objectOutput.writeByte(0);
        objectOutput.writeInt(this.map.size());
        Iterator itA12 = AnonymousClass001.A12(this.map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            objectOutput.writeObject(entryA13.getKey());
            objectOutput.writeObject(entryA13.getValue());
        }
    }

    public C18300lz() {
        C08540Fu c08540Fu = C08540Fu.A00;
        C24750yX.A0G(c08540Fu, 1);
        this.map = c08540Fu;
    }

    private final Object readResolve() {
        return this.map;
    }
}
