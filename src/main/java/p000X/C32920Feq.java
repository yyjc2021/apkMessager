package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;

/* renamed from: X.Feq */
/* loaded from: classes7.dex */
public final class C32920Feq {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public Map A03;
    public Map A04;

    public final LiveData A00(Context context, long j) {
        Map map = this.A03;
        Long lValueOf = Long.valueOf(j);
        Object objDistinctUntilChanged = map.get(lValueOf);
        if (objDistinctUntilChanged == null) {
            Map map2 = this.A04;
            Object objA00 = map2.get(lValueOf);
            if (objA00 == null) {
                objA00 = ((GDW) C273418w.A0D(this.A01)).A00(context, this.A00, j);
                map2.put(lValueOf, objA00);
            }
            objDistinctUntilChanged = Transformations.distinctUntilChanged(AbstractC26232CZp.A00(((C30392ELa) C273418w.A0D(this.A02)).A00(j), Transformations.distinctUntilChanged((LiveData) objA00), new HLP()));
            map.put(lValueOf, objDistinctUntilChanged);
        }
        return (LiveData) objDistinctUntilChanged;
    }
}
