package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ga7, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34477Ga7 implements View.OnClickListener {
    public long A00;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA09 = AbstractC165627oS.A09(view, 337165096);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.A00 > 500) {
            FFc fFc = (FFc) view;
            EP4 ep4 = fFc.A07;
            MontageBucketPreview montageBucketPreview = fFc.A08;
            if (ep4 != null && montageBucketPreview != null) {
                long j = montageBucketPreview.A03.A00;
                EWJ ewj = ep4.A00.A00;
                if (ewj.getChildFragmentManager().A0a("montage_viewer_fragment") == null && ewj.A05 != null) {
                    C3LE c3le = (C3LE) C273418w.A0D(ewj.A0F);
                    ImmutableList immutableList = ewj.A05;
                    if (immutableList == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    FV2 fv2A00 = c3le.A00(immutableList, j);
                    C145666r4 c145666r4 = (C145666r4) C273418w.A0D(ewj.A0G);
                    FbUserSession fbUserSession = ewj.A02;
                    if (fbUserSession == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C34365GKb c34365GKbA02 = c145666r4.A02(fbUserSession, EnumC143056mU.A0J);
                    c34365GKbA02.A0L = fv2A00.A01;
                    c34365GKbA02.A01 = fv2A00.A00;
                    c34365GKbA02.A09 = new F1U(ewj, 2);
                    c34365GKbA02.A02(ewj.mFragmentManager);
                }
            }
        }
        this.A00 = jCurrentTimeMillis;
        C0DX.A0B(33021332, iA09);
    }
}
