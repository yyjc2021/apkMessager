package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.nio.ByteOrder;
import java.nio.LongBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.pytorch.IValue;
import org.pytorch.Tensor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O4J implements Function {

    /* renamed from: $t */
    public final int f2989$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public O4J(Object obj, Object obj2, String str, int i) {
        this.f2989$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A02 = str;
    }

    public static int A00(int i, int i2) {
        return (Integer.rotateLeft(i2 ^ (Integer.rotateLeft(i * (-862048943), 15) * 461845907), 13) * 5) - 430675100;
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x0245 A[Catch: all -> 0x03d3, LOOP:6: B:209:0x0241->B:211:0x0245, LOOP_END, TryCatch #1 {, blocks: (B:168:0x00d1, B:170:0x00dd, B:173:0x00ff, B:174:0x0119, B:176:0x012d, B:177:0x0137, B:179:0x013f, B:184:0x015d, B:188:0x0175, B:202:0x01f1, B:205:0x01fc, B:206:0x0204, B:193:0x0180, B:198:0x019f, B:200:0x01a5, B:201:0x01d2, B:207:0x0208, B:216:0x02a0, B:219:0x02b4, B:220:0x02b7, B:222:0x02cb, B:224:0x02cf, B:208:0x0231, B:209:0x0241, B:211:0x0245, B:214:0x026e, B:215:0x0279, B:225:0x02da, B:227:0x02f2, B:230:0x0319, B:232:0x0342, B:234:0x034b, B:236:0x0359, B:237:0x0365, B:238:0x0375, B:239:0x0388, B:247:0x03cc, B:248:0x03d2, B:244:0x03b7, B:245:0x03be, B:246:0x03c5), top: B:260:0x00d1, outer: #2, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x026e A[Catch: all -> 0x03d3, LOOP:7: B:213:0x026c->B:214:0x026e, LOOP_END, TryCatch #1 {, blocks: (B:168:0x00d1, B:170:0x00dd, B:173:0x00ff, B:174:0x0119, B:176:0x012d, B:177:0x0137, B:179:0x013f, B:184:0x015d, B:188:0x0175, B:202:0x01f1, B:205:0x01fc, B:206:0x0204, B:193:0x0180, B:198:0x019f, B:200:0x01a5, B:201:0x01d2, B:207:0x0208, B:216:0x02a0, B:219:0x02b4, B:220:0x02b7, B:222:0x02cb, B:224:0x02cf, B:208:0x0231, B:209:0x0241, B:211:0x0245, B:214:0x026e, B:215:0x0279, B:225:0x02da, B:227:0x02f2, B:230:0x0319, B:232:0x0342, B:234:0x034b, B:236:0x0359, B:237:0x0365, B:238:0x0375, B:239:0x0388, B:247:0x03cc, B:248:0x03d2, B:244:0x03b7, B:245:0x03be, B:246:0x03c5), top: B:260:0x00d1, outer: #2, inners: #3 }] */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        C48121Mu6 c48121Mu6;
        int length;
        int i;
        int i2;
        ME4 me4;
        Object obj2;
        if (this.f2989$t != 0) {
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
            if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
                C45874Lle c45874Lle = (C45874Lle) obj2;
                if (c45874Lle.A0w() != null && c45874Lle.A0w().A0O(C45611Lgs.class, -882740035) != null && AbstractC165607oQ.A0F(c45874Lle.A0w(), C45611Lgs.class, -882740035).A0L(245609042, C45610Lgr.class, 1058343474) != null) {
                    AbstractC44811L6q.A10(C18N.A0J(AbstractC165607oQ.A0F(c45874Lle.A0w(), C45611Lgs.class, -882740035), C45610Lgr.class, 245609042, 1058343474), C58462jc.class, 924875591, 1006763763);
                    TreeJNI treeJNIA0H = AbstractC165607oQ.A0H(C18N.A0J(AbstractC165607oQ.A0F(c45874Lle.A0w(), C45611Lgs.class, -882740035), C45610Lgr.class, 245609042, 1058343474), C58462jc.class, 924875591, 1006763763);
                    C48620NCs c48620NCs = ((C48369N0m) this.A00).A06;
                    String str = this.A02;
                    C48c c48cA0V = C18P.A0V(c48620NCs.A00);
                    c48cA0V.CkF(C18N.A0S(((C29051Hk) c48620NCs.A01.get()).A04(AbstractC28041Cc.A0B, "live_collection_and_storage/"), "location_os_permission_value"), str);
                    c48cA0V.commit();
                    return treeJNIA0H;
                }
            }
            C18960nH.A0E("DefaultLocationPermissionStateRepository", "Received invalid result when updating location permission");
            return null;
        }
        String str2 = (String) obj;
        if (str2 == null) {
            C18960nH.A0F("CloakingDetectionTorchTextPDCNNPredictor", "Model is not available");
            return null;
        }
        try {
            C48628NDc c48628NDc = (C48628NDc) this.A00;
            AtomicReference atomicReference = c48628NDc.A05;
            atomicReference.set(AbstractC47462MiW.A00(str2));
            try {
                C0M4 c0m4 = c48628NDc.A04;
                C18N.A0V(c0m4).markerPoint(48889857, "pdcnn_inference_start");
                String str3 = this.A02;
                synchronized (c48628NDc) {
                    C46777MPj c46777MPj = (C46777MPj) atomicReference.get();
                    if (c46777MPj == null) {
                        throw AnonymousClass001.A0P("Module not initialized");
                    }
                    String[] strArrSplit = str3.split("\\s+");
                    int length2 = strArrSplit.length;
                    LongBuffer longBufferAsLongBuffer = AbstractC44813L6s.A0l(length2 * 256 * 8).asLongBuffer();
                    for (String str4 : strArrSplit) {
                        long[] jArr = new long[256];
                        Charset charsetForName = Charset.forName("UTF-8");
                        int[] iArr = new int[16];
                        int i3 = 0;
                        int iA01 = 0;
                        do {
                            int iAbs = (int) Math.abs(iA01);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (StandardCharsets.UTF_8.equals(charsetForName)) {
                                int length3 = str4.length();
                                int iA00 = iAbs;
                                int i4 = 0;
                                int i5 = 0;
                                int i6 = 0;
                                while (i5 + 4 <= length3) {
                                    char cCharAt = str4.charAt(i5);
                                    char cCharAt2 = str4.charAt(i5 + 1);
                                    char cCharAt3 = str4.charAt(i5 + 2);
                                    char cCharAt4 = str4.charAt(i5 + 3);
                                    if (cCharAt >= '\u0080' || cCharAt2 >= '\u0080' || cCharAt3 >= '\u0080' || cCharAt4 >= '\u0080') {
                                        break;
                                    }
                                    iA00 = A00(cCharAt | (cCharAt2 << '\b') | (cCharAt3 << 16) | (cCharAt4 << 24), iA00);
                                    i5 += 4;
                                    i6 += 4;
                                }
                                long j = 0;
                                while (i5 < length3) {
                                    char cCharAt5 = str4.charAt(i5);
                                    if (cCharAt5 < '\u0080') {
                                        j |= cCharAt5 << i4;
                                        i4 += 8;
                                        i6++;
                                    } else if (cCharAt5 < '\u0800') {
                                        j |= (((cCharAt5 >>> 6) | 192) | (((cCharAt5 & '?') | 128) << 8)) << i4;
                                        i4 += 16;
                                        i6 += 2;
                                    } else if (cCharAt5 < '\ud800' || cCharAt5 > '\udfff') {
                                        j |= ((((cCharAt5 >>> '\f') | 224) | ((((cCharAt5 >>> 6) & 63) | 128) << 8)) | (((cCharAt5 & '?') | 128) << 16)) << i4;
                                        i4 += 24;
                                        i6 += 3;
                                    } else {
                                        if (Character.codePointAt(str4, i5) != cCharAt5) {
                                            i5++;
                                            j |= (((((r13 >>> 18) | 240) | ((((r13 >>> 12) & 63) | 128) << 8)) | ((((r13 >>> 6) & 63) | 128) << 16)) | (((r13 & 63) | 128) << 24)) << i4;
                                            i6 += 4;
                                        } else {
                                            byte[] bytes = str4.toString().getBytes(charsetForName);
                                            length = bytes.length;
                                            Preconditions.checkPositionIndexes(0, length, length);
                                            int i7 = 0;
                                            i = 0;
                                            while (i + 4 <= length) {
                                                iAbs = A00((bytes[i + 3] << 24) | ((bytes[i + 2] & 255) << 16) | ((bytes[i + 1] & 255) << 8) | (bytes[i] & 255), iAbs);
                                                i += 4;
                                            }
                                            int i8 = 0;
                                            while (i < length) {
                                                i7 ^= (bytes[i] & 255) << i8;
                                                i++;
                                                i8 += 8;
                                            }
                                            int iRotateLeft = ((Integer.rotateLeft(i7 * (-862048943), 15) * 461845907) ^ iAbs) ^ length;
                                            int i9 = (iRotateLeft ^ (iRotateLeft >>> 16)) * (-2048144789);
                                            int i10 = (i9 ^ (i9 >>> 13)) * (-1028477387);
                                            i2 = i10 ^ (i10 >>> 16);
                                            me4 = new ME4();
                                        }
                                    }
                                    if (i4 >= 32) {
                                        iA00 = A00((int) j, iA00);
                                        j >>>= 32;
                                        i4 -= 32;
                                    }
                                    i5++;
                                }
                                int iRotateLeft2 = ((Integer.rotateLeft(((int) j) * (-862048943), 15) * 461845907) ^ iA00) ^ i6;
                                int i11 = (iRotateLeft2 ^ (iRotateLeft2 >>> 16)) * (-2048144789);
                                int i12 = (i11 ^ (i11 >>> 13)) * (-1028477387);
                                i2 = i12 ^ (i12 >>> 16);
                                me4 = new ME4();
                            } else {
                                byte[] bytes2 = str4.toString().getBytes(charsetForName);
                                length = bytes2.length;
                                Preconditions.checkPositionIndexes(0, length, length);
                                int i72 = 0;
                                i = 0;
                                while (i + 4 <= length) {
                                }
                                int i82 = 0;
                                while (i < length) {
                                }
                                int iRotateLeft3 = ((Integer.rotateLeft(i72 * (-862048943), 15) * 461845907) ^ iAbs) ^ length;
                                int i92 = (iRotateLeft3 ^ (iRotateLeft3 >>> 16)) * (-2048144789);
                                int i102 = (i92 ^ (i92 >>> 13)) * (-1028477387);
                                i2 = i102 ^ (i102 >>> 16);
                                me4 = new ME4();
                            }
                            me4.hash = i2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            iA01 = me4.A01();
                            iArr[i3 / 16] = iA01;
                            i3 += 16;
                        } while (i3 < 256);
                        int i13 = 0;
                        int i14 = 0;
                        do {
                            int i15 = iArr[i13];
                            int i16 = 0;
                            do {
                                jArr[i14] = AbstractC47485Miu.A00[i15 & 3];
                                i15 >>= 2;
                                i16++;
                                i14++;
                            } while (i16 < 16);
                            i13++;
                        } while (i13 < 16);
                        longBufferAsLongBuffer.put(jArr);
                    }
                    long[] jArr2 = {1, length2, 256};
                    MHJ mhj = MHJ.CONTIGUOUS;
                    Tensor.checkArgument(AnonymousClass001.A1S(longBufferAsLongBuffer), "Data buffer must be not null", new Object[0]);
                    Tensor.checkShape(jArr2);
                    Tensor.checkShapeAndDataCapacityConsistency(longBufferAsLongBuffer.capacity(), jArr2);
                    Tensor.checkArgument(longBufferAsLongBuffer.isDirect(), "Data buffer must be direct (java.nio.ByteBuffer#allocateDirect)", new Object[0]);
                    Tensor.checkArgument(longBufferAsLongBuffer.order() == ByteOrder.nativeOrder(), "Data buffer must have native byte order (java.nio.ByteOrder#nativeOrder)", new Object[0]);
                    C50400OQx c50400OQx = new C50400OQx(jArr2, mhj);
                    c50400OQx.A00 = longBufferAsLongBuffer;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    IValue[] tuple = c46777MPj.A00.forward(IValue.from(c50400OQx)).toTuple();
                    if (tuple.length < 2) {
                        throw AnonymousClass001.A0P("Inference output should be at least length of two.");
                    }
                    Tensor[] tensorList = tuple[0].toTensorList();
                    if (tensorList.length < 2) {
                        throw AnonymousClass001.A0P("Inference output tensor list should be at least length of two.");
                    }
                    IValue[] list = tuple[1].toList();
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (IValue iValue : list) {
                        arrayListA0t.add(iValue.toStr());
                    }
                    String strA02 = ((C48661NFd) c48628NDc.A01.get()).A02("bi_pdcnn", "7");
                    try {
                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                        c48628NDc.A00 = jSONObjectA15;
                        AbstractC44811L6q.A1Q("label_values", arrayListA0t, jSONObjectA15);
                        c48628NDc.A00.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, strA02);
                        C48121Mu6 c48121Mu62 = C48121Mu6.A04;
                        float[] dataAsFloatArray = tensorList[0].getDataAsFloatArray();
                        float[] dataAsFloatArray2 = tensorList[1].getDataAsFloatArray();
                        JSONObject jSONObject = c48628NDc.A00;
                        AbstractC22360AkL.A1O(jSONObject, strA02);
                        c48121Mu6 = new C48121Mu6();
                        c48121Mu6.A03 = dataAsFloatArray;
                        c48121Mu6.A02 = dataAsFloatArray2;
                        c48121Mu6.A01 = jSONObject;
                        c48121Mu6.A00 = strA02;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } catch (JSONException unused) {
                        throw AnonymousClass001.A0P("Could not create JSON object for metadata");
                    }
                }
                C18N.A0V(c0m4).markerPoint(48889857, "pdcnn_inference_end");
                return c48121Mu6;
            } catch (Throwable th) {
                C18960nH.A0I("CloakingDetectionTorchTextPDCNNPredictor", "Model inference failed. ", th);
                C48628NDc.A00(c48628NDc, th);
                return null;
            }
        } catch (Throwable th2) {
            C18960nH.A0I("CloakingDetectionTorchTextPDCNNPredictor", AbstractC36434HSp.A00(79), th2);
            C48628NDc.A00((C48628NDc) this.A00, th2);
            return null;
        }
    }
}
