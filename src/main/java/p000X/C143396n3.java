package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.StickerPack;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.6n3 */
/* loaded from: classes4.dex */
public final class C143396n3 {
    public InterfaceC76673fl A00;
    public final C142846m9 A01;
    public final C143316mv A02 = (C143316mv) AbstractC272018e.A09(null, 49535);
    public final C143406n4 A03;

    public C143396n3(C45U c45u) {
        this.A00 = c45u.BBz();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A01 = (C142846m9) C1C7.A03(null, C1BN.A06(interfaceC90234Iy), 66705);
        this.A03 = (C143406n4) C272118f.A01(49543);
    }

    public void A00(FbUserSession fbUserSession, C1NL c1nl) {
        boolean zA1S;
        ImmutableList immutableListA0c;
        Parcelable parcelable = c1nl.A00.getParcelable("stickerPack");
        AnonymousClass066.A00(parcelable);
        StickerPack stickerPack = (StickerPack) parcelable;
        C142846m9 c142846m9 = this.A01;
        C24750yX.A0G(stickerPack, 0);
        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
        contentValuesA0A.put("pack_id", stickerPack.A0B);
        SQLiteDatabase sQLiteDatabaseA0E = AbstractC93734aB.A0E(c142846m9);
        AbstractC058503g.A01(sQLiteDatabaseA0E, 1916136803);
        try {
            AbstractC058503g.A00(-722596585);
            sQLiteDatabaseA0E.insertWithOnConflict("closed_download_preview_sticker_packs", null, contentValuesA0A, 4);
            AbstractC058503g.A00(605879535);
            sQLiteDatabaseA0E.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabaseA0E, -821485597);
            Object objA03 = C1C7.A03(this.A00, fbUserSession, 66663);
            C139266fc c139266fc = (C139266fc) objA03;
            synchronized (objA03) {
                zA1S = AnonymousClass001.A1S(c139266fc.A01);
            }
            if (zA1S) {
                synchronized (objA03) {
                    immutableListA0c = c139266fc.A01;
                    if (immutableListA0c == null) {
                        immutableListA0c = C18N.A0c();
                    }
                }
                ArrayList arrayListA00 = AbstractC29301Ir.A00(Math.max(0, immutableListA0c.size() - 1));
                C4GG it = immutableListA0c.iterator();
                while (it.hasNext()) {
                    StickerPack stickerPack2 = (StickerPack) it.next();
                    if (!stickerPack2.A0B.equals(stickerPack.A0B)) {
                        arrayListA00.add(stickerPack2);
                    }
                }
                c139266fc.A0C(arrayListA00);
            }
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabaseA0E, 1072533483);
            throw th;
        }
    }
}
