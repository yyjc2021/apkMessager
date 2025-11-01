package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerPickerUiState;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: X.Bcn */
/* loaded from: classes6.dex */
public final class C24252Bcn extends C1H4 {
    public FbUserSession A00;
    public C0WF A01;
    public boolean A02;

    /* JADX WARN: Removed duplicated region for block: B:85:0x00b8  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Drawable c38273IEg;
        Uri uriA04;
        Executor executor = (Executor) C2J4.A00(c479229a, C29361DrO.A00, AbstractC22352AkD.A1b(c479229a));
        ExecutorService executorService = (ExecutorService) C2J4.A00(c479229a, C29362DrP.A00, new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, C22398Aky.A04(c479229a, this, 0));
        C2JG c2jgA002 = C2JB.A00(c479229a, C29365DrS.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29364DrR.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, C29363DrQ.A00);
        MusicStickerPickerUiState musicStickerPickerUiState = (MusicStickerPickerUiState) AbstractC51082Nu.A00(c479229a, this.A01);
        if (musicStickerPickerUiState == null) {
            C41681s6 c41681s6 = c479229a.A06;
            return C2H5.A03(c41681s6, AbstractC165627oS.A0V(c41681s6));
        }
        MusicData musicData = musicStickerPickerUiState.A04;
        String str = musicData.A08;
        if (str == null) {
            str = musicData.A09;
        }
        if (!C24750yX.areEqual(c2jgA003.A00(), str) && c2jgA004.A00() != null) {
            c2jgA003.A03(str);
            c2jgA004.A03(null);
        }
        CL0 cl0 = musicStickerPickerUiState.A03;
        int iOrdinal = cl0.ordinal();
        if (iOrdinal == 0) {
            c38273IEg = new C38273IEg(C41681s6.A00(c479229a.A06), this.A00, this.A02, false);
        } else if (iOrdinal == 1 || iOrdinal == 2) {
            Context contextA00 = C41681s6.A00(c479229a.A06);
            boolean z = musicData.A0E;
            int i = iOrdinal == 1 ? 0 : 1;
            String str2 = musicData.A0C;
            String str3 = musicData.A0B;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
            c38273IEg = new C38274IEh(contextA00, C43911wQ.A01(contextA00, C0RG.A0C), uriA04, null, null, str2, str3, i, false, z, true, false, false);
        } else {
            if (iOrdinal != 3) {
                throw C18N.A16();
            }
            if (c2jgA004.A00() != null) {
                c38273IEg = (Drawable) c2jgA004.A00();
            } else {
                Uri uriA042 = null;
                try {
                    uriA042 = C0C4.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                c38273IEg = null;
                if (uriA042 != null) {
                    C1E6.A0E(new EGA(14, musicData, c479229a, c2jgA004), ((BitmapUtil) AbstractC272018e.A05(82889)).A07(uriA042, CallerContext.A0B("MusicStickerPreview"), executorService), executor);
                }
            }
        }
        if (c2jgA002.A00() != cl0) {
            c2jgA002.A03(cl0);
            if (c38273IEg != null) {
                c2jgA00.A03(c38273IEg);
            } else {
                c38273IEg = (Drawable) c2jgA00.A00();
            }
        } else if (c38273IEg == null) {
        }
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(c38273IEg, c2h4A0V.A00, 0);
        c49312FhA0g.A1J(c38273IEg.getIntrinsicWidth());
        c49312FhA0g.A19(c38273IEg.getIntrinsicHeight());
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0g);
        return C2H5.A03(c41681s62, c2h4A0V);
    }
}
