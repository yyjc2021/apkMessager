package p000X;

import com.facebook.inspiration.audiosharing.model.AudioTranscriptionTokenParam;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public final class QMQ {
    public final /* synthetic */ QNW A00;

    public QMQ(QNW qnw) {
        this.A00 = qnw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ int A00(Object obj) {
        int i;
        List list = (List) obj;
        C24750yX.A0G(list, 0);
        C066307b c066307bA1J = AbstractC16250gj.A1J(list);
        QNW qnw = this.A00;
        ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA1J);
        Iterator it = c066307bA1J.iterator();
        while (it.hasNext()) {
            int iA00 = ((AbstractC09700Me) it).A00();
            int iA06 = AbstractC93754aD.A06(list, iA00);
            Number number = (Number) AbstractC12100Xa.A0a(list, iA00 + 1);
            int iIntValue = number != null ? number.intValue() : qnw.A00.size();
            ImmutableList immutableList = qnw.A00;
            int size = immutableList.size();
            if (iIntValue > size) {
                iIntValue = size;
            }
            if (iIntValue < 1) {
                iIntValue = 1;
            }
            AudioTranscriptionTokenParam audioTranscriptionTokenParam = (AudioTranscriptionTokenParam) immutableList.get(iA06);
            AudioTranscriptionTokenParam audioTranscriptionTokenParam2 = (AudioTranscriptionTokenParam) immutableList.get(iIntValue - 1);
            ImmutableList immutableListSubList = immutableList.subList(iA06, iIntValue);
            C24750yX.A0C(immutableListSubList);
            Iterator<E> it2 = immutableListSubList.iterator();
            int i2 = 0;
            int length = 0;
            while (it2.hasNext()) {
                length += ((AudioTranscriptionTokenParam) it2.next()).A02.length() + 1;
            }
            if (length > 35) {
                i = iA06 + 1 == iIntValue ? 0 : 2000;
            }
            int i3 = length - 27;
            int i4 = i3 * i3;
            Pattern pattern = QBP.A00;
            int i5 = C18O.A1V(audioTranscriptionTokenParam.A02, pattern) ? MapboxConstants.ANIMATION_DURATION_SHORT : 0;
            String str = audioTranscriptionTokenParam2.A02;
            int i6 = C18O.A1V(str, pattern) ? -150 : 0;
            if (str.length() == 1) {
                i2 = 50;
            }
            AnonymousClass001.A1J(arrayListA1R, i + i4 + i5 + i6 + i2);
        }
        return AbstractC12100Xa.A0F(arrayListA1R);
    }
}
