package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.impl.WorkDatabase;
import com.facebook.omnistore.mqtt.MessagePublisher;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.InputStream;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.concurrent.Callable;

/* renamed from: X.8sB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8sB implements Callable {

    /* renamed from: $t */
    public final int f513$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    @NeverInline
    public C8sB(Object obj, Object obj2, String str, int i) {
        this.f513$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        C81243pv c81243pvCfH;
        try {
            switch (this.f513$t) {
                case 0:
                    C102684qn c102684qn = (C102684qn) this.A00;
                    AbstractCollection abstractCollection = (AbstractCollection) this.A01;
                    String str = this.A02;
                    WorkDatabase workDatabase = c102684qn.A02;
                    abstractCollection.addAll((Collection) DBUtil__DBUtil_androidKt.A02(((C103464se) workDatabase.A0N()).A01, new C44820L7b(str, 9), true, false));
                    return workDatabase.A0M().BP0(str);
                case 1:
                    C177878Xi c177878Xi = (C177878Xi) this.A00;
                    ((C1CI) c177878Xi.A02.get()).A00();
                    C02M.A05("decodePayload", -231495871);
                    try {
                        String str2 = this.A02;
                        InputStream inputStreamOpenRawResource = null;
                        try {
                            try {
                                inputStreamOpenRawResource = c177878Xi.A00.getResources().openRawResource(R.raw.header);
                                byte[] bArrDecode = Base64.decode(str2, 0);
                                int length = bArrDecode.length - 3;
                                int i = length + 607;
                                byte[] bArr = new byte[i];
                                inputStreamOpenRawResource.read(bArr, 0, 607);
                                bArr[162] = bArrDecode[1];
                                bArr[160] = bArrDecode[2];
                                System.arraycopy(bArrDecode, 3, bArr, 607, length);
                                inputStreamOpenRawResource.close();
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inMutable = true;
                                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i, options);
                                C02M.A00(1370632564);
                                return bitmapDecodeByteArray;
                            } catch (IOException e) {
                                C18N.A0I(c177878Xi.A01).softReport(AbstractC93724aA.A00(1391), e);
                                throw e;
                            }
                        } catch (Throwable th) {
                            if (inputStreamOpenRawResource != null) {
                                inputStreamOpenRawResource.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        C02M.A00(-1861910278);
                        throw th2;
                    }
                case 2:
                    MessagePublisher messagePublisher = (MessagePublisher) this.A01;
                    C81243pv c81243pvCfH2 = messagePublisher.mqttPushServiceClientManager.CfH();
                    String str3 = this.A02;
                    byte[] bArr2 = (byte[]) this.A00;
                    messagePublisher.monotonicClock.now();
                    if (!c81243pvCfH2.A09(str3, bArr2, 60000L)) {
                        throw new Exception() { // from class: X.9a0
                        };
                    }
                    c81243pvCfH2.A07();
                    return null;
                default:
                    C200429eP c200429eP = (C200429eP) this.A00;
                    c81243pvCfH = ((HOL) c200429eP.A02.get()).CfH();
                    String str4 = this.A02;
                    byte[] bArr3 = (byte[]) this.A01;
                    ((C0Js) c200429eP.A01.get()).now();
                    if (c81243pvCfH.A09(str4, bArr3, 60000L)) {
                        return null;
                    }
                    throw new Exception() { // from class: X.9a1
                    };
            }
        } finally {
            c81243pvCfH.A07();
        }
        c81243pvCfH.A07();
    }
}
