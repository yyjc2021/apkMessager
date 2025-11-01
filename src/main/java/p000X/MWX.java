package p000X;

import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.pytorch.executorch.EValue;
import org.pytorch.executorch.Tensor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MWX {
    public C46948MXp A00;

    public C46107LqW A00(C5GU c5gu, List list) {
        EValue[] eValueArr;
        float[] fArrCopyOfRange;
        List list2;
        C24750yX.A0G(list, 0);
        C46948MXp c46948MXp = this.A00;
        c5gu.A01("prediction_start");
        AbstractC47255Mf3.A00(c46948MXp.A00, c5gu, "");
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            AbstractC22356AkH.A1V(Integer.valueOf(i), obj, arrayListA1S);
            i = i2;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = arrayListA1S.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((String) ((C03R) next).second).length() > 0) {
                arrayListA0t.add(next);
            }
        }
        ArrayList arrayListA0r = C18O.A0r(list);
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayListA0r.add(null);
        }
        if (arrayListA0t.isEmpty()) {
            c5gu.A01("prediction_end");
            return AbstractC44810L6p.A0P(arrayListA0r, "all input strings are empty", false);
        }
        try {
            c5gu.A01("validation_start");
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                String str = (String) ((C03R) next2).second;
                List list3 = c46948MXp.A03;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        if (!((C46931MWv) it3.next()).A00(str).A02) {
                            break;
                        }
                    }
                }
                arrayListA0t2.add(next2);
            }
            c5gu.A01("validation_end");
            c5gu.A01("tokenization_start");
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            Iterator it4 = arrayListA0t2.iterator();
            while (it4.hasNext()) {
                C03R c03rA12 = AbstractC22353AkE.A12(it4);
                int iA01 = AnonymousClass001.A01(c03rA12.first);
                List listDFO = c46948MXp.A02.DFO((String) c03rA12.second);
                if (listDFO.isEmpty()) {
                    arrayListA0r.set(iA01, null);
                } else {
                    List list4 = c46948MXp.A04;
                    C24750yX.A0G(list4, 0);
                    Iterator it5 = list4.iterator();
                    while (it5.hasNext()) {
                        listDFO = ((OU2) it5.next()).Ciz(listDFO);
                    }
                    AbstractC22356AkH.A1V(Integer.valueOf(iA01), listDFO, arrayListA0t3);
                }
            }
            c5gu.A01("tokenization_end");
            if (arrayListA0t3.isEmpty()) {
                c5gu.A01("prediction_end");
                return AbstractC44810L6p.A0P(arrayListA0r, "all input strings are invalid", false);
            }
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t3);
            Iterator it6 = arrayListA0t3.iterator();
            while (it6.hasNext()) {
                arrayListA1S2.add(new C22571Anq((List) AbstractC22353AkE.A12(it6).second, 20));
            }
            MR0 mr0 = c46948MXp.A01;
            if (arrayListA1S2.isEmpty()) {
                list2 = C17700kr.A00;
            } else {
                c5gu.A01("input_transform_start");
                AbstractC12100Xa.A0b(", ", "", "", arrayListA1S2, null, -1);
                if (arrayListA1S2.isEmpty()) {
                    eValueArr = new EValue[0];
                } else {
                    ArrayList arrayListA1S3 = AnonymousClass177.A1S(arrayListA1S2);
                    Iterator it7 = arrayListA1S2.iterator();
                    while (it7.hasNext()) {
                        arrayListA1S3.add(mr0.A00.AtN().DFd((C22571Anq) it7.next()));
                    }
                    List list5 = (List) arrayListA1S3.get(0);
                    int size2 = list5.size();
                    int size3 = arrayListA1S2.size();
                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                    loop14: for (int i4 = 0; i4 < size2; i4++) {
                        long[] jArr = ((Tensor) list5.get(i4)).shape;
                        long j = Arrays.copyOf(jArr, jArr.length)[1];
                        long[] jArr2 = new long[((int) j) * size3];
                        int i5 = 0;
                        for (Object obj2 : arrayListA1S3) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                break loop14;
                            }
                            long[] dataAsLongArray = ((Tensor) ((List) obj2).get(i4)).getDataAsLongArray();
                            int i7 = (int) j;
                            int i8 = i5 * i7;
                            int length = dataAsLongArray.length;
                            if (length > i7) {
                                length = i7;
                            }
                            System.arraycopy(dataAsLongArray, 0, jArr2, i8, length);
                            i5 = i6;
                        }
                        Tensor tensorFromBlob = Tensor.fromBlob(jArr2, new long[]{size3, j});
                        C24750yX.A0F(tensorFromBlob);
                        arrayListA0t4.add(tensorFromBlob);
                    }
                    ArrayList arrayListA1S4 = AnonymousClass177.A1S(arrayListA0t4);
                    Iterator it8 = arrayListA0t4.iterator();
                    while (it8.hasNext()) {
                        arrayListA1S4.add(EValue.from((Tensor) it8.next()));
                    }
                    eValueArr = (EValue[]) arrayListA1S4.toArray(new EValue[0]);
                }
                c5gu.A01("input_transform_end");
                c5gu.A01("model_forward_start");
                EValue[] eValueArrForward = mr0.A01.forward((EValue[]) Arrays.copyOf(eValueArr, eValueArr.length));
                c5gu.A01("model_forward_end");
                C09U c09uA00 = C09T.A00(eValueArrForward);
                while (c09uA00.hasNext()) {
                    ((EValue) c09uA00.next()).toTensor().getDataAsFloatArray();
                }
                c5gu.A01("result_reformat_start");
                ArrayList arrayListA0u = AnonymousClass001.A0u(arrayListA1S2.size());
                Iterator it9 = arrayListA1S2.iterator();
                int i9 = 0;
                while (it9.hasNext()) {
                    int i10 = i9 + 1;
                    C22571Anq c22571Anq = (C22571Anq) it9.next();
                    ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                    C09U c09uA002 = C09T.A00(eValueArrForward);
                    while (c09uA002.hasNext()) {
                        Tensor tensor = ((EValue) c09uA002.next()).toTensor();
                        long[] jArr3 = tensor.shape;
                        Tensor.checkShape(jArr3);
                        int i11 = 1;
                        for (long j2 : jArr3) {
                            i11 = (int) (i11 * j2);
                        }
                        int size4 = (int) (i11 / arrayListA1S2.size());
                        int i12 = i9 * size4;
                        int i13 = size4 + i12;
                        float[] dataAsFloatArray = tensor.getDataAsFloatArray();
                        C24750yX.A0F(dataAsFloatArray);
                        int length2 = dataAsFloatArray.length;
                        if (i13 > length2) {
                            i13 = length2;
                        }
                        C066307b c066307bA09 = AbstractC066207a.A09(i12, i13);
                        if (c066307bA09.isEmpty()) {
                            fArrCopyOfRange = new float[0];
                        } else {
                            int i14 = c066307bA09.A00;
                            int i15 = c066307bA09.A01 + 1;
                            C10H.A0L(i15, length2);
                            fArrCopyOfRange = Arrays.copyOfRange(dataAsFloatArray, i14, i15);
                            C24750yX.A0C(fArrCopyOfRange);
                        }
                        int length3 = fArrCopyOfRange.length;
                        long[] jArr4 = {length3};
                        Tensor.checkShape(jArr4);
                        Tensor.checkShapeAndDataCapacityConsistency(length3, jArr4);
                        Tensor.checkShape(jArr4);
                        FloatBuffer floatBufferAsFloatBuffer = AbstractC44813L6s.A0l(((int) jArr4[0]) * 4).asFloatBuffer();
                        floatBufferAsFloatBuffer.put(fArrCopyOfRange);
                        OR6 or6 = new OR6(jArr4);
                        or6.A00 = floatBufferAsFloatBuffer;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t5.add(EValue.from(or6));
                    }
                    arrayListA0u.add(mr0.A00.B3p().DFY(c22571Anq, arrayListA0t5.toArray(new EValue[0])));
                    i9 = i10;
                }
                c5gu.A01("result_reformat_end");
                list2 = arrayListA0u;
            }
            Iterator it10 = arrayListA0t3.iterator();
            int i16 = 0;
            while (it10.hasNext()) {
                Object next3 = it10.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                int iA012 = AnonymousClass001.A01(((C03R) next3).first);
                if (i16 < list2.size()) {
                    arrayListA0r.set(iA012, list2.get(i16));
                }
                i16 = i17;
            }
            c5gu.A01("prediction_end");
            return AbstractC44811L6q.A0I(arrayListA0r, null);
        } catch (Exception e) {
            c5gu.A01("prediction_end");
            return AbstractC44812L6r.A0f(C17700kr.A00, e);
        }
    }
}
