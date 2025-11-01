package p000X;

import com.facebook.inspiration.model.movableoverlay.music.InspirationMusicStickerInfo;
import com.facebook.musicpicker.models.MusicLyricsLineModel;
import com.facebook.musicpicker.models.MusicLyricsLineWordOffsetsModel;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qac, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53765Qac {
    public int A00;
    public int A01;
    public C52665PrH A02;
    public ImmutableList A03;
    public boolean A04;

    public C53765Qac(InspirationMusicStickerInfo inspirationMusicStickerInfo) throws Throwable {
        int i = inspirationMusicStickerInfo.A02;
        int i2 = inspirationMusicStickerInfo.A01;
        String str = inspirationMusicStickerInfo.A0D;
        String str2 = inspirationMusicStickerInfo.A0E;
        C24750yX.A0C(str2);
        String str3 = inspirationMusicStickerInfo.A0I;
        C24750yX.A0C(str3);
        String str4 = inspirationMusicStickerInfo.A0B;
        C24750yX.A0C(str4);
        C52665PrH c52665PrH = new C52665PrH();
        c52665PrH.A01 = i;
        c52665PrH.A00 = i2;
        c52665PrH.A03 = str;
        c52665PrH.A04 = str2;
        c52665PrH.A05 = str3;
        c52665PrH.A02 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c52665PrH;
        this.A01 = inspirationMusicStickerInfo.A05;
        this.A00 = inspirationMusicStickerInfo.A04;
        A00(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(C53765Qac c53765Qac) throws Throwable {
        C52665PrH c52665PrH = c53765Qac.A02;
        NFB nfb = (NFB) C272118f.A01(131793);
        C1BN.A0A();
        ImmutableList immutableListA01 = nfb.A01(c52665PrH.A03);
        if (immutableListA01 == null || immutableListA01.isEmpty()) {
            return;
        }
        C4GG c4ggA0e = C18N.A0e(immutableListA01);
        while (true) {
            if (!c4ggA0e.hasNext()) {
                break;
            }
            MusicLyricsLineModel musicLyricsLineModel = (MusicLyricsLineModel) c4ggA0e.next();
            String str = musicLyricsLineModel.A03;
            if (str != null && str.length() != 0) {
                c53765Qac.A04 = AbstractC50863Ofy.A1T(musicLyricsLineModel.A02);
                break;
            }
        }
        if (!C0DB.A01(immutableListA01)) {
            MusicLyricsLineModel musicLyricsLineModel2 = (MusicLyricsLineModel) immutableListA01.get(0);
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            ImmutableList.m410of();
            int length = "\u2026".length();
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            MusicLyricsLineWordOffsetsModel musicLyricsLineWordOffsetsModel = new MusicLyricsLineWordOffsetsModel();
            musicLyricsLineWordOffsetsModel.A00 = length;
            musicLyricsLineWordOffsetsModel.A01 = 1;
            musicLyricsLineWordOffsetsModel.A02 = 0;
            musicLyricsLineWordOffsetsModel.A03 = 0;
            musicLyricsLineWordOffsetsModel.A04 = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builderA0x2.add((Object) musicLyricsLineWordOffsetsModel);
            ImmutableList immutableListBuild = builderA0x2.build();
            int i = musicLyricsLineModel2.A01;
            C2N6.A07(immutableListBuild, "wordOffsets");
            builderA0x.add((Object) new MusicLyricsLineModel(immutableListBuild, "\u2026", i, 0));
            C4GG c4ggA0e2 = C18N.A0e(immutableListA01);
            while (c4ggA0e2.hasNext()) {
                MusicLyricsLineModel musicLyricsLineModel3 = (MusicLyricsLineModel) c4ggA0e2.next();
                String str2 = musicLyricsLineModel3.A03;
                if (str2 == null || str2.length() == 0) {
                    int i2 = musicLyricsLineModel3.A01;
                    int i3 = musicLyricsLineModel3.A00;
                    C2N6.A07(immutableListBuild, "wordOffsets");
                    musicLyricsLineModel3 = new MusicLyricsLineModel(immutableListBuild, "\u2026", i3, i2);
                }
                builderA0x.add((Object) musicLyricsLineModel3);
            }
            immutableListA01 = C1C4.A01(builderA0x);
        }
        c53765Qac.A03 = immutableListA01;
    }

    public final int A01() {
        ImmutableList immutableList = this.A03;
        if (immutableList != null) {
            return immutableList.size();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A02(int i) {
        int iA00;
        C1BN.A0A();
        ImmutableList immutableList = this.A03;
        if (immutableList == null || immutableList.isEmpty()) {
            return -1;
        }
        int iA06 = ECF.A06(immutableList);
        if (QCb.A00 >= immutableList.size()) {
            iA00 = QCb.A00(immutableList, i);
            QCb.A00 = iA00;
        } else if (i >= AbstractC50866Og1.A0D(immutableList, QCb.A00)) {
            iA00 = QCb.A00;
            if (iA00 != iA06) {
                if (i < AbstractC50866Og1.A0D(immutableList, iA00 + 1)) {
                    iA00 = QCb.A00;
                } else {
                    int i2 = QCb.A00;
                    iA00 = i2 + 1;
                    if (iA00 != iA06 && i >= AbstractC50866Og1.A0D(immutableList, i2 + 2)) {
                    }
                    QCb.A00 = iA00;
                }
            }
        } else if (iA06 > 0) {
            iA00 = QCb.A00 - 1;
            if (i < AbstractC50866Og1.A0D(immutableList, iA00)) {
            }
            QCb.A00 = iA00;
        }
        return (iA00 < 0 || iA00 >= A01() + (-1) || ((long) (i - this.A02.A01)) >= 300 || ((long) (A04(iA00).A00 - i)) >= 300 || !C18N.A1X(C1CO.A08(), 36317706592531252L)) ? iA00 : iA00 + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A03(int i) {
        boolean z;
        if (this.A03 == null || i < 0) {
            z = false;
        } else {
            z = true;
            if (i >= A01()) {
            }
        }
        Preconditions.checkArgument(z);
        ImmutableList immutableList = this.A03;
        if (immutableList != null) {
            return AbstractC50866Og1.A0D(immutableList, i);
        }
        throw AnonymousClass001.A0O();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MusicLyricsLineModel A04(int i) {
        boolean z;
        if (this.A03 == null || i < 0) {
            z = false;
        } else {
            z = true;
            if (i >= A01()) {
            }
        }
        Preconditions.checkArgument(z);
        ImmutableList immutableList = this.A03;
        if (immutableList != null) {
            return (MusicLyricsLineModel) AbstractC93744aC.A0g(immutableList, i);
        }
        throw AnonymousClass001.A0O();
    }
}
