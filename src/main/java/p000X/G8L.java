package p000X;

import android.content.Context;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import java.util.Map;

/* loaded from: classes7.dex */
public final class G8L {
    public final Map A00 = ECF.A0E(0);

    public synchronized GLJ A00(Context context, C2B8 c2b8) {
        GLJ glj;
        Preconditions.checkNotNull(context);
        String strA0k = AbstractC10760Rg.A0k(c2b8._loggingName, ":", AbstractC31971Xk.A00(context) ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
        Map map = this.A00;
        glj = (GLJ) map.get(strA0k);
        if (glj == null) {
            glj = (GLJ) AbstractC272018e.A05(99821);
            map.put(strA0k, glj);
        }
        return glj;
    }
}
