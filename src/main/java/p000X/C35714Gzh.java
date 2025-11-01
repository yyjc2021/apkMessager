package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dogfooding.p042ui.bottomsheet.DogfoodingAssistantBottomSheetActivity;

/* renamed from: X.Gzh */
/* loaded from: classes7.dex */
public final class C35714Gzh implements InterfaceC163847l9 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ DogfoodingAssistantBottomSheetActivity A02;
    public final /* synthetic */ C145216qE A03;

    public C35714Gzh(Context context, FbUserSession fbUserSession, DogfoodingAssistantBottomSheetActivity dogfoodingAssistantBottomSheetActivity, C145216qE c145216qE) {
        this.A02 = dogfoodingAssistantBottomSheetActivity;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A03 = c145216qE;
    }

    @Override // p000X.InterfaceC163847l9
    public /* bridge */ /* synthetic */ C1GB Cpl(C41681s6 c41681s6, Object obj) {
        ENZ enz = (ENZ) obj;
        C24750yX.A0G(enz, 1);
        return DogfoodingAssistantBottomSheetActivity.A1A(this.A00, this.A01, this.A02, enz, this.A03);
    }

    @Override // p000X.InterfaceC163847l9
    public C1GB Cq0(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        ENZ enzA00 = ENZ.A00();
        return DogfoodingAssistantBottomSheetActivity.A1A(this.A00, this.A01, this.A02, enzA00, this.A03);
    }
}
