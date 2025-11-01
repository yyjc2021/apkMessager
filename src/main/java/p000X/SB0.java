package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.storage.cask.fbapps.FBCask;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SB0 extends AbstractC88994Cz {
    public FbUserSession A00;
    public FBCask A01;

    public static final SB0 A00(Object obj) {
        SB0 sb0 = new SB0(ImmutableList.m414of((Object) new SAz(), (Object) new SAy(), (Object) new SAx(), (Object) new LZd()), AbstractC165597oP.A00(551), 50);
        sb0.A00 = (FbUserSession) obj;
        sb0.A01 = (FBCask) C272118f.A01(131131);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sb0;
    }

    @Override // p000X.C44x
    public void A07(SQLiteDatabase sQLiteDatabase) {
        C58829TdN.A0A(sQLiteDatabase, this.A01.A01(this.A00, 2089273984));
    }
}
