package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: X.ODc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50116ODc implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSettingsResultHandler$handleThreadSettingsResult$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ FbUserSession A02;

    public RunnableC50116ODc(Context context, Intent intent, FbUserSession fbUserSession) {
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A01 = intent;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        ThreadKey threadKey;
        String stringExtra;
        AbstractC272018e.A05(147874);
        Context context = this.A00;
        Intent intent = this.A01;
        Bitmap bitmapDecodeStream = null;
        if (intent != null && (stringExtra = intent.getStringExtra(C18M.A00(335))) != null && stringExtra.length() != 0) {
            try {
                FileInputStream fileInputStreamOpenFileInput = context.openFileInput(stringExtra);
                bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStreamOpenFileInput);
                fileInputStreamOpenFileInput.close();
                AbstractC44811L6q.A1O(stringExtra);
            } catch (Exception unused) {
            }
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (bitmapDecodeStream != null) {
            arrayListA0t.add(bitmapDecodeStream);
        }
        ThreadKey threadKey2 = null;
        if (intent != null && (threadKey = (ThreadKey) intent.getParcelableExtra(C18M.A00(2162))) != null) {
            threadKey2 = threadKey;
        }
        C52W c52w = (C52W) C272118f.A01(131190);
        N3P n3p = new N3P();
        n3p.A00(context);
        n3p.A0R = arrayListA0t;
        n3p.A01(FN1.A0T);
        n3p.A02(true);
        n3p.A06 = threadKey2;
        c52w.A0C(new NE8(n3p));
    }
}
