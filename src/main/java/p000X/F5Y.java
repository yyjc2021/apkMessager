package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F5Y extends AbstractC35722Gzq implements CallerContextable {
    public static final String __redex_internal_original_name = "DeltaThreadFolderHandler";
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C100654n3 A03;
    public GQV A04;

    public static boolean A00(C32394FEw c32394FEw) {
        C32394FEw.A00(c32394FEw, 14);
        int iOrdinal = ((C35814H3e) C32394FEw.A00(c32394FEw, 14)).folder.ordinal();
        return iOrdinal == 1 || iOrdinal == 2;
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C32394FEw c32394FEw = (C32394FEw) c34199GCc.A02;
        C35814H3e c35814H3e = (C35814H3e) C32394FEw.A00(c32394FEw, 14);
        ThreadKey threadKeyA01 = this.A04.A01(c35814H3e.threadKey);
        EnumC28011By enumC28011ByA00 = EnumC28011By.A00(AbstractC165607oQ.A1A(GQV.A04, c35814H3e.folder));
        if (!A00(c32394FEw)) {
            ECF.A0g(this.A01).A03(EnumC28011By.A0M, ImmutableList.m411of((Object) threadKeyA01));
        }
        C1OF c1ofA0e = ECF.A0e(this.A02);
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.ACTION_THREAD_FOLDER_UPDATED");
        intentA08.putExtra("thread_key", threadKeyA01);
        intentA08.putExtra("folder_name", enumC28011ByA00.dbName);
        C1OF.A02(intentA08, c1ofA0e);
    }
}
