package p000X;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.0rK */
/* loaded from: classes.dex */
public final class C21240rK implements Externalizable {
    public static final long serialVersionUID = 0;
    public Collection collection = C17700kr.A00;
    public int tag = 0;

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        Collection collectionA1P;
        C24750yX.A0G(objectInput, 0);
        byte b = objectInput.readByte();
        int i = b & 1;
        if ((b & (-2)) != 0) {
            throw new InvalidObjectException(AbstractC10760Rg.A0R("Unsupported flags value: ", '.', b));
        }
        int i2 = objectInput.readInt();
        if (i2 < 0) {
            throw new InvalidObjectException(AbstractC10760Rg.A0R("Illegal size value: ", '.', i2));
        }
        int i3 = 0;
        if (i == 0) {
            C09H c09h = new C09H(i2);
            while (i3 < i2) {
                c09h.add(objectInput.readObject());
                i3++;
            }
            collectionA1P = AbstractC16950jO.A1P(c09h);
        } else {
            if (i != 1) {
                throw new InvalidObjectException(AbstractC10760Rg.A0R("Unsupported collection type tag: ", '.', i));
            }
            C0GJ c0gj = C0GJ.A00;
            C0GJ c0gj2 = new C0GJ(new C0GK(i2));
            while (i3 < i2) {
                c0gj2.add(objectInput.readObject());
                i3++;
            }
            collectionA1P = C0MC.A04(c0gj2);
        }
        this.collection = collectionA1P;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        C24750yX.A0G(objectOutput, 0);
        objectOutput.writeByte(this.tag);
        objectOutput.writeInt(this.collection.size());
        Iterator it = this.collection.iterator();
        while (it.hasNext()) {
            objectOutput.writeObject(it.next());
        }
    }

    public C21240rK() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private final Object readResolve() {
        return this.collection;
    }
}
