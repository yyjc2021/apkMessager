package p000X;

import com.facebook.inspiration.audiosharing.model.AudioTranscriptionTokenParam;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QNW {
    public final ImmutableList A00;
    public final QMQ A01;
    public final C52589Ppw A02;

    public QNW(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 1);
        this.A00 = immutableList;
        QMQ qmq = new QMQ(this);
        this.A01 = qmq;
        ArrayList arrayListA1E = AbstractC16250gj.A1E(AbstractC93734aB.A10());
        Iterator<E> it = this.A00.iterator();
        int i = 0;
        int length = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            AudioTranscriptionTokenParam audioTranscriptionTokenParam = (AudioTranscriptionTokenParam) it.next();
            if (length != 0 && audioTranscriptionTokenParam.A02.length() + length + 1 > 35) {
                AnonymousClass001.A1J(arrayListA1E, i);
                length = 0;
            }
            length += audioTranscriptionTokenParam.A02.length() + 1;
            i = i2;
        }
        C52589Ppw c52589Ppw = new C52589Ppw();
        c52589Ppw.A01 = qmq;
        c52589Ppw.A02 = arrayListA1E;
        c52589Ppw.A00 = 500;
        c52589Ppw.A03 = new Random(42L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c52589Ppw;
    }

    public final List A00() {
        ArrayList arrayListA0v;
        int size = this.A00.size();
        if (size == 0) {
            return C17700kr.A00;
        }
        if (size == 1) {
            return C24750yX.A07(AbstractC93734aB.A10());
        }
        C52589Ppw c52589Ppw = this.A02;
        Object obj = c52589Ppw.A02;
        QMQ qmq = c52589Ppw.A01;
        int iA00 = qmq.A00(obj);
        int i = c52589Ppw.A00;
        int i2 = iA00;
        Object obj2 = obj;
        for (int i3 = 0; i3 < i; i3++) {
            float fA01 = AbstractC066207a.A01(1.0f - (i3 / i), 0.01f, 1.0f);
            Random random = c52589Ppw.A03;
            List list = (List) obj2;
            AbstractC93754aD.A1N(random, list, 1);
            while (true) {
                int iNextInt = random.nextInt(3);
                if (iNextInt == 0) {
                    if (list.size() > 1) {
                        arrayListA0v = AnonymousClass001.A0v(list);
                        arrayListA0v.remove(random.nextInt(AbstractC22353AkE.A05(list, 1)) + 1);
                        break;
                    }
                } else if (iNextInt == 1) {
                    int iNextInt2 = random.nextInt(list.size()) + 1;
                    int iA06 = AbstractC93754aD.A06(list, iNextInt2 - 1) + 1;
                    Number number = (Number) AbstractC12100Xa.A0a(list, iNextInt2);
                    int iIntValue = number != null ? number.intValue() : qmq.A00.A00.size();
                    if (iA06 < iIntValue) {
                        arrayListA0v = AnonymousClass001.A0v(list);
                        QNW qnw = qmq.A00;
                        int iNextInt3 = iA06 + random.nextInt(iIntValue - iA06);
                        if (iNextInt2 < 0 || iNextInt2 > list.size()) {
                            throw AnonymousClass001.A0P("Check failed.");
                        }
                        if (iNextInt3 < 0 || iNextInt3 >= qnw.A00.size()) {
                            throw AnonymousClass001.A0P("Check failed.");
                        }
                        arrayListA0v.add(iNextInt2, Integer.valueOf(iNextInt3));
                    }
                } else if (list.size() > 1) {
                    int iNextInt4 = random.nextInt(AbstractC22353AkE.A05(list, 1)) + 1;
                    Number number2 = (Number) AbstractC12100Xa.A0a(list, iNextInt4);
                    if (number2 != null) {
                        int iIntValue2 = number2.intValue() + (random.nextBoolean() ? 1 : -1);
                        Number number3 = (Number) AbstractC12100Xa.A0a(list, iNextInt4 - 1);
                        int iIntValue3 = number3 != null ? number3.intValue() : 1;
                        Number number4 = (Number) AbstractC12100Xa.A0a(list, iNextInt4 + 1);
                        int iIntValue4 = number4 != null ? number4.intValue() : qmq.A00.A00.size();
                        if (iIntValue3 <= iIntValue2 && iIntValue2 < iIntValue4) {
                            arrayListA0v = AnonymousClass001.A0v(list);
                            QNW qnw2 = qmq.A00;
                            if (iNextInt4 < 0 || iNextInt4 >= list.size()) {
                                throw AnonymousClass001.A0P("Check failed.");
                            }
                            if (iIntValue2 < 0 || iIntValue2 >= qnw2.A00.size()) {
                                throw AnonymousClass001.A0P("Check failed.");
                            }
                            arrayListA0v.set(iNextInt4, Integer.valueOf(iIntValue2));
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            int iA002 = qmq.A00(arrayListA0v);
            if ((iA002 < iA00 ? 1.0f : (float) Math.exp((-(iA002 - iA00)) / fA01)) > random.nextFloat()) {
                obj2 = arrayListA0v;
                iA00 = iA002;
                if (iA002 < i2) {
                    obj = arrayListA0v;
                    i2 = iA002;
                }
            }
        }
        return (List) obj;
    }
}
