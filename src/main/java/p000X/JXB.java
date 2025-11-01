package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class JXB {
    public View A00;
    public ViewGroup A01;
    public FbUserSession A02;
    public TriState A03;
    public JYU A04;
    public CircularArtPickerView A05;
    public boolean A06;
    public boolean A07;

    public static final void A00(JXB jxb) {
        C40757JRc c40757JRc;
        ImmutableList immutableListM411of;
        CircularArtPickerView circularArtPickerView = jxb.A05;
        if (circularArtPickerView != null) {
            JYI jyi = circularArtPickerView.A0H;
            if (jyi != null) {
                TriState triState = jxb.A03;
                if (triState.isSet() && jyi.A06 == triState.asBoolean()) {
                    return;
                }
            }
            if (jxb.A07) {
                c40757JRc = new C40757JRc();
                c40757JRc.A00 = EnumC39797Iv4.A03;
                immutableListM411of = ImmutableList.m411of((Object) "2537180659653483");
            } else {
                TriState triState2 = jxb.A03;
                if (!triState2.isSet()) {
                    return;
                }
                c40757JRc = new C40757JRc();
                c40757JRc.A00 = EnumC39797Iv4.A03;
                immutableListM411of = ImmutableList.m411of((Object) (triState2.asBoolean(false) ? "394683184533797" : "1343613402464599"));
                c40757JRc.A02 = jxb.A03.asBoolean();
            }
            c40757JRc.A01 = immutableListM411of;
            circularArtPickerView.A0W(jxb.A02, new JYI(c40757JRc));
        }
    }

    public final void A01() {
        CircularArtPickerView circularArtPickerView = this.A05;
        if (circularArtPickerView != null) {
            circularArtPickerView.A0H = null;
            CustomLinearLayout customLinearLayout = circularArtPickerView.A0M;
            if (customLinearLayout != null) {
                customLinearLayout.setVisibility(0);
            }
            BetterRecyclerView betterRecyclerView = circularArtPickerView.A0i;
            if (betterRecyclerView != null) {
                betterRecyclerView.setVisibility(4);
            }
            circularArtPickerView.A0N = false;
            View view = circularArtPickerView.A02;
            if (view != null) {
                view.setSelected(false);
            }
            circularArtPickerView.A02 = null;
            this.A06 = false;
            this.A03 = TriState.UNSET;
        }
    }
}
