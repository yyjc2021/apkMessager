package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.R5i, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54426R5i implements InterfaceC55908RsA {
    public C03R A00;
    public final ValueMapFilterModel A01;

    @NeverInline
    public C54426R5i(ValueMapFilterModel valueMapFilterModel) {
        C24750yX.A0G(valueMapFilterModel, 1);
        this.A01 = valueMapFilterModel;
    }

    @Override // p000X.InterfaceC55908RsA
    public C53536QNb AKf(QFP qfp, String str) {
        C24750yX.A0G(qfp, 1);
        return new C53536QNb(qfp, -1.0f);
    }

    @Override // p000X.InterfaceC55908RsA
    public void CAq() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // p000X.InterfaceC55908RsA
    public void DHN(C54357R2e c54357R2e, int i) {
        Float fA00;
        float[] fArr = {1.0f, 1.0f};
        float[] fArr2 = {0.5f, 0.5f};
        Set setKeySet = c54357R2e.A02.keySet();
        C24750yX.A0C(setKeySet);
        Iterator it = setKeySet.iterator();
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.01f;
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C24750yX.A0G(strA0h, 0);
            C53536QNb c53536QNb = (C53536QNb) c54357R2e.A02.get(strA0h);
            if (c53536QNb != null && (fA00 = c53536QNb.A00(i)) != null) {
                switch (strA0h.hashCode()) {
                    case -852420922:
                        if (!strA0h.equals("center_0")) {
                            break;
                        } else {
                            fArr2[0] = fA00.floatValue();
                            break;
                        }
                    case -852420921:
                        if (!strA0h.equals("center_1")) {
                            break;
                        } else {
                            fArr2[1] = fA00.floatValue();
                            break;
                        }
                    case 583595847:
                        if (!strA0h.equals("cornerRadius")) {
                            break;
                        } else {
                            fFloatValue2 = fA00.floatValue();
                            break;
                        }
                    case 863776371:
                        if (!strA0h.equals("shapeSize_0")) {
                            break;
                        } else {
                            fArr[0] = fA00.floatValue();
                            break;
                        }
                    case 863776372:
                        if (!strA0h.equals("shapeSize_1")) {
                            break;
                        } else {
                            fArr[1] = fA00.floatValue();
                            break;
                        }
                    case 1176381897:
                        if (!strA0h.equals("rotationDegrees")) {
                            break;
                        } else {
                            fFloatValue = fA00.floatValue();
                            break;
                        }
                    case 1719101051:
                        if (!strA0h.equals("featherAlpha")) {
                            break;
                        } else {
                            fFloatValue3 = fA00.floatValue();
                            break;
                        }
                }
            }
        }
        C52649Pqx c52649Pqx = new C52649Pqx();
        c52649Pqx.A04 = fArr;
        c52649Pqx.A03 = fArr2;
        c52649Pqx.A02 = fFloatValue;
        c52649Pqx.A00 = fFloatValue2;
        c52649Pqx.A01 = fFloatValue3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ValueMapFilterModel valueMapFilterModel = this.A01;
        valueMapFilterModel.A07("shapeSize", fArr);
        valueMapFilterModel.A07("center", c52649Pqx.A03);
        valueMapFilterModel.A04("rotationDegrees", Float.valueOf(c52649Pqx.A02));
        valueMapFilterModel.A04("cornerRadius", Float.valueOf(c52649Pqx.A00));
        valueMapFilterModel.A04("featherAlpha", Float.valueOf(c52649Pqx.A01));
        this.A00 = C18N.A17(Integer.valueOf(i), c52649Pqx);
    }

    @Override // p000X.InterfaceC55908RsA
    public void DIK(C54357R2e c54357R2e, Map map, int i) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            long jA07 = AnonymousClass001.A07(entryA13.getKey());
            InterfaceC55544RkD interfaceC55544RkD = (InterfaceC55544RkD) entryA13.getValue();
            int i2 = ((int) jA07) + i;
            if (interfaceC55544RkD instanceof RB3) {
                RB3 rb3 = (RB3) interfaceC55544RkD;
                QQX qqx = rb3.A00;
                Iterator itA122 = AnonymousClass001.A12(rb3.A01);
                while (itA122.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                    c54357R2e.A01(qqx, AnonymousClass001.A0j(entryA132), C18N.A00(entryA132.getValue()), i2);
                }
            }
        }
    }
}
