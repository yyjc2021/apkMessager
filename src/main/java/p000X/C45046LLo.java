package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.facebookpay.logging.FBPayLoggerData;

/* renamed from: X.LLo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public class C45046LLo extends ViewModel {
    public NND A00;
    public FBPayLoggerData A01;

    public final LiveData A00(C46754MOi c46754MOi) {
        C24750yX.A0G(c46754MOi, 0);
        NND nnd = this.A00;
        FBPayLoggerData fBPayLoggerData = this.A01;
        C24750yX.A0F(fBPayLoggerData);
        return nnd.A04(c46754MOi, fBPayLoggerData);
    }
}
