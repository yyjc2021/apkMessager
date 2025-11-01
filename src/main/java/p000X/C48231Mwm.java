package p000X;

import com.facebook.odin.model.Example;
import com.facebook.odin.model.FeatureData;
import com.facebook.odin.model.Type;
import com.facebook.spm.SentencePieceModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.pytorch.IValue;
import org.pytorch.Tensor;

/* renamed from: X.Mwm */
/* loaded from: classes9.dex */
public final class C48231Mwm {
    public C46107LqW A00(C5GU c5gu, SentencePieceModel sentencePieceModel, List list, C46777MPj c46777MPj) {
        Example example = (Example) list.get(0);
        C24750yX.A0G(example, 0);
        HashMap map = example.A03;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(map);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (((FeatureData) entryA13.getValue()).A02 == Type.A0D) {
                AbstractC93754aD.A1Q(entryA13, linkedHashMapA10);
            }
        }
        String str = ((FeatureData) AbstractC12100Xa.A0N(linkedHashMapA10.values())).A04;
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            return AbstractC44810L6p.A0P(C17700kr.A00, "No string input provided", false);
        }
        int[] iArrEncode = sentencePieceModel.encode(str);
        ArrayList arrayListA0u = AnonymousClass001.A0u(iArrEncode.length);
        for (int i : iArrEncode) {
            AnonymousClass001.A1J(arrayListA0u, i + 1);
        }
        c5gu.A01("spm_encode_end");
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0u);
        Iterator it = arrayListA0u.iterator();
        while (it.hasNext()) {
            C18N.A1R(arrayListA1R, C18P.A08(it));
        }
        Tensor tensorFromBlob = Tensor.fromBlob(AbstractC12100Xa.A19(arrayListA1R), new long[]{1, arrayListA0u.size()});
        Tensor tensorFromBlob2 = Tensor.fromBlob(new long[]{arrayListA0u.size()}, new long[]{1});
        int size = arrayListA0u.size();
        long[] jArr = new long[size];
        for (int i2 = 0; i2 < size; i2++) {
            jArr[i2] = 1;
        }
        Tensor tensorFromBlob3 = Tensor.fromBlob(jArr, new long[]{1, arrayListA0u.size()});
        c5gu.A01("feature_transform_end");
        float[] dataAsFloatArray = c46777MPj.A00.forward(IValue.dictStringKeyFrom(AbstractC165637oT.A0z("pad_mask", IValue.from(tensorFromBlob3), C18N.A17("token_ids", IValue.from(tensorFromBlob)), C18N.A17("seq_lens", IValue.from(tensorFromBlob2))))).toTensor().getDataAsFloatArray();
        c5gu.A01("pytorch_forward_end");
        C24750yX.A0F(dataAsFloatArray);
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(dataAsFloatArray.length);
        for (float f : dataAsFloatArray) {
            arrayListA0u2.add(Double.valueOf(f));
        }
        return AbstractC44810L6p.A0P(arrayListA0u2, null, true);
    }
}
