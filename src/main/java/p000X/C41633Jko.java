package p000X;

import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.Emoji;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.Jko, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41633Jko {
    public static final Map A09;
    public View A00;
    public View A01;
    public ImageView A02;
    public FbUserSession A03;
    public C273418w A04;
    public C42569KCp A05;
    public C40809JTk A06;
    public boolean A07;
    public boolean A08;

    static {
        ImmutableMap immutableMapM426of = ImmutableMap.m426of((Object) AbstractC93734aB.A10(), (Object) Float.valueOf(0.5f), (Object) 1, (Object) Float.valueOf(0.75f), (Object) AbstractC22354AkF.A0s(), (Object) Float.valueOf(1.167f));
        C24750yX.A0C(immutableMapM426of);
        A09 = immutableMapM426of;
    }

    public static final void A00(C41633Jko c41633Jko, boolean z) {
        View view;
        C40809JTk c40809JTk;
        Number number;
        Emoji emoji;
        C40809JTk c40809JTk2 = c41633Jko.A06;
        if (c40809JTk2 != null && (emoji = c40809JTk2.A02) != null) {
            c41633Jko.A02.setImageDrawable(AbstractC165627oS.A0y(c41633Jko.A04).AbQ(emoji));
        }
        if (c41633Jko.A08 && (c40809JTk = c41633Jko.A06) != null) {
            float fFloatValue = 1.0f;
            if (c40809JTk.A05 && (number = (Number) AbstractC93744aC.A0h(A09, c40809JTk.A00)) != null) {
                fFloatValue = number.floatValue();
            }
            AbstractC36439HSu.A1C(c41633Jko.A02, fFloatValue, z ? 1 : 0);
        }
        C40809JTk c40809JTk3 = c41633Jko.A06;
        if (c40809JTk3 != null) {
            boolean z2 = c40809JTk3.A04;
            boolean z3 = c40809JTk3.A05;
            float f = z2 ? 0.75f : 1.0f;
            float f2 = z3 ? 1.0f : 0.0f;
            if (!c41633Jko.A08) {
                f = 1.4f;
            }
            View view2 = c41633Jko.A01;
            if (z) {
                view2.animate().setDuration(200L).scaleX(f).scaleY(f);
                view = c41633Jko.A00;
                C24750yX.A0F(view.animate().setDuration(200L).scaleX(f2).scaleY(f2));
            } else {
                view2.setScaleX(f);
                view2.setScaleY(f);
                view = c41633Jko.A00;
                view.setScaleX(f2);
                view.setScaleY(f2);
            }
            if (!c41633Jko.A07) {
                view.setVisibility(4);
            }
            C40809JTk c40809JTk4 = c41633Jko.A06;
            view2.setSelected(c40809JTk4 != null && c40809JTk4.A05);
        }
    }
}
