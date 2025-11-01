package p000X;

import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.4XK, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4XK implements Externalizable, Serializable {
    public static final long serialVersionUID = 1;
    public byte[] json;

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        int i;
        byte[] bArrA05;
        int i2 = objectInput.readInt();
        if (i2 <= 100000) {
            bArrA05 = new byte[i2];
            objectInput.readFully(bArrA05, 0, i2);
        } else {
            C8R0 c8r0 = new C8R0(LocationComponentCompassEngine.SENSOR_DELAY_MICROS);
            try {
                c8r0.A01();
                byte[] bArr = c8r0.A01;
                loop0: while (true) {
                    i = 0;
                    do {
                        int iMin = Math.min(bArr.length - i, i2);
                        objectInput.readFully(bArr, 0, iMin);
                        i2 -= iMin;
                        i += iMin;
                        if (i2 == 0) {
                            break loop0;
                        }
                    } while (i != bArr.length);
                    C8R0.A00(c8r0);
                    bArr = c8r0.A01;
                }
                c8r0.A00 = i;
                bArrA05 = c8r0.A05();
            } finally {
            }
        }
        this.json = bArrA05;
    }

    public Object readResolve() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objA0s;
        try {
            byte[] bArr = this.json;
            C83013t6 c83013t6 = C82953t0.A00;
            if (bArr == null) {
                throw C18O.A0T("argument \"%s\" is null", new Object[]{"content"});
            }
            C38921mD c38921mD = c83013t6._config;
            AbstractC78133k5 abstractC78133k5A0J = c83013t6._parserFactory.A0J(bArr);
            int i = c38921mD._parserFeaturesToChange;
            if (i != 0) {
                abstractC78133k5A0J.A1M(c38921mD._parserFeatures, i);
            }
            AbstractC78133k5 abstractC78133k5A00 = C83013t6.A00(abstractC78133k5A0J, c83013t6);
            try {
                C39081mW c39081mW = new C39081mW(abstractC78133k5A00, c83013t6._config, c83013t6._context);
                EnumC39391nP enumC39391nPA01 = C83013t6.A01(abstractC78133k5A00, c39081mW, c83013t6);
                if (enumC39391nPA01 == EnumC39391nP.A09) {
                    objA0s = c83013t6._valueToUpdate;
                    if (objA0s == null) {
                        objA0s = C83013t6.A03(c39081mW, c83013t6).B2d(c39081mW);
                    }
                } else {
                    objA0s = (enumC39391nPA01 == EnumC39391nP.A01 || enumC39391nPA01 == EnumC39391nP.A02) ? c83013t6._valueToUpdate : c39081mW.A0s(abstractC78133k5A00, c83013t6._valueType, C83013t6.A03(c39081mW, c83013t6), c83013t6._valueToUpdate);
                }
                if (c83013t6._config.A0G(EnumC38931mE.A0E)) {
                    C83013t6.A08(abstractC78133k5A00, c83013t6._valueType, c83013t6);
                }
                abstractC78133k5A00.close();
                return objA0s;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        abstractC78133k5A00.close();
                        throw th2;
                    } catch (Throwable th3) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th3);
                        throw th2;
                    }
                }
            }
        } catch (IOException e) {
            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Failed to JDK deserialize `JsonNode` value: ", e.getMessage()), e);
        }
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeInt(this.json.length);
        objectOutput.write(this.json);
    }
}
