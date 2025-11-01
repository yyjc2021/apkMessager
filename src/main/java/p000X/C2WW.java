package p000X;

import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.2WW */
/* loaded from: classes2.dex */
public final class C2WW implements C47R {
    public SerialDescriptor A00;
    public final Enum[] A01;
    public final C0K4 A02;

    public C2WW(String str, Enum[] enumArr) {
        C24750yX.A0G(enumArr, 2);
        this.A01 = enumArr;
        this.A02 = AnonymousClass016.A01(new Function0() { // from class: X.2WX
            public final /* synthetic */ String A00;
            public final /* synthetic */ C2WW A01;

            public /* synthetic */ C2WX(String str2, C2WW this) {
                c2ww = this;
                str = str2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C2WW c2ww = c2ww;
                String str2 = str;
                SerialDescriptor serialDescriptor = c2ww.A00;
                if (serialDescriptor != null) {
                    return serialDescriptor;
                }
                Enum[] enumArr2 = c2ww.A01;
                C55433Rhn c55433Rhn = new C55433Rhn(str2, enumArr2.length);
                for (Enum r0 : enumArr2) {
                    c55433Rhn.A00(r0.name());
                }
                return c55433Rhn;
            }
        });
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        int iAMq = decoder.AMq(getDescriptor());
        if (iAMq >= 0) {
            Enum[] enumArr = this.A01;
            if (iAMq < enumArr.length) {
                return enumArr[iAMq];
            }
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(iAMq);
        sbA0k.append(" is not among valid ");
        sbA0k.append(getDescriptor().BD6());
        sbA0k.append(" enum values, values size is ");
        sbA0k.append(this.A01.length);
        throw new C79363mS(sbA0k.toString());
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.A02.getValue();
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C24750yX.A0G(encoder, 0);
        C24750yX.A0G(obj, 1);
        Enum[] enumArr = this.A01;
        int iA00 = AbstractC061004r.A00(enumArr, obj);
        if (iA00 != -1) {
            encoder.AQw(getDescriptor(), iA00);
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(obj);
        sbA0k.append(" is not a valid enum ");
        sbA0k.append(getDescriptor().BD6());
        sbA0k.append(", must be one of ");
        String string = Arrays.toString(enumArr);
        C24750yX.A0C(string);
        throw new C79363mS(AnonymousClass001.A0e(string, sbA0k));
    }

    public String toString() {
        return AbstractC10760Rg.A0a("kotlinx.serialization.internal.EnumSerializer<", getDescriptor().BD6(), '>');
    }
}
