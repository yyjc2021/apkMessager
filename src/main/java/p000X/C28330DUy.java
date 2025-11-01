package p000X;

import android.content.Context;
import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.components.enhancedcreation.UgcEnhancedCreationPersonalityPillsLayoutManager;
import redex.C$StoreFenceHelper;

/* renamed from: X.DUy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28330DUy implements InterfaceC90334Jk {
    public static final C28330DUy A00 = new C28330DUy();

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        float f = RecyclerView.A1F;
        C51286OpT c51286OpT = new C51286OpT(16, 16);
        UgcEnhancedCreationPersonalityPillsLayoutManager ugcEnhancedCreationPersonalityPillsLayoutManager = new UgcEnhancedCreationPersonalityPillsLayoutManager();
        ugcEnhancedCreationPersonalityPillsLayoutManager.A00 = context;
        ugcEnhancedCreationPersonalityPillsLayoutManager.A02 = c51286OpT;
        ugcEnhancedCreationPersonalityPillsLayoutManager.A01 = new SparseArray();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C23217Az9 c23217Az9 = new C23217Az9(context);
        c23217Az9.A1G(ugcEnhancedCreationPersonalityPillsLayoutManager);
        c23217Az9.A0w(0);
        return c23217Az9;
    }
}
