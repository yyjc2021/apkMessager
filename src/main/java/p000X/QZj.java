package p000X;

import com.facebook.musicpicker.models.MusicLyricsLineModel;
import com.facebook.musicpicker.models.MusicLyricsLineWordOffsetsModel;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* loaded from: classes10.dex */
public final class QZj {
    public float A00;
    public int A01;
    public Integer A02;
    public final QHR A03;
    public final int A04;
    public final int A05;
    public final C53765Qac A06;

    public QZj(C53765Qac c53765Qac, int i, int i2) {
        this.A06 = c53765Qac;
        this.A05 = i;
        this.A04 = i2;
        QHR qhr = new QHR();
        this.A03 = qhr;
        qhr.A01 = 0;
        qhr.A00 = 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int A00(int i) {
        boolean z;
        if (i >= 0) {
            z = i < this.A06.A01();
        }
        Preconditions.checkArgument(z);
        C53765Qac c53765Qac = this.A06;
        if (i == c53765Qac.A01() - 1) {
            return Integer.MAX_VALUE;
        }
        return c53765Qac.A03(i + 1) - c53765Qac.A03(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float A01(int i) {
        boolean z;
        int iA01 = this.A06.A01();
        if (i >= 0) {
            z = i < iA01;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PhraseProgressCalculator");
        sbA0k.append(": invalid phrase index ");
        sbA0k.append(i);
        sbA0k.append(" for phrase count ");
        sbA0k.append(iA01);
        Preconditions.checkArgument(z, AnonymousClass001.A0e(" in getPhraseActiveStateProgressVelocity()", sbA0k), new Object[0]);
        int iA00 = A00(i);
        int i2 = this.A04;
        float f = iA00;
        float fMax = Math.max(1.0f, ((0 + i2) + this.A05) / f);
        return (iA00 - (((int) (0.0f / fMax)) + ((int) (i2 / fMax)))) / f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0115, code lost:
    
        r0 = r0 - 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(int i) {
        float f;
        float f2;
        Integer num;
        if (i < 0) {
            C18960nH.A0N("PhraseProgressCalculator", "currentTimeMs %d is negative in calculate method call", AnonymousClass001.A1Z(i));
            return;
        }
        try {
            C53765Qac c53765Qac = this.A06;
            int iA02 = c53765Qac.A02(i);
            if (iA02 < 0) {
                C52665PrH c52665PrH = c53765Qac.A02;
                C18960nH.A0P("PhraseProgressCalculator", "getActivePhraseForTime() called on empty Lyrics array for songId: %s, title: %s, artist: %s", c52665PrH.A04, c52665PrH.A05, c52665PrH.A02);
                this.A01 = iA02;
                num = C0RG.A0C;
            } else {
                if (iA02 < c53765Qac.A01() - 1) {
                    this.A01 = iA02;
                    Preconditions.checkElementIndex(iA02, c53765Qac.A01());
                    int iA00 = A00(this.A01);
                    int iA03 = c53765Qac.A03(this.A01);
                    int i2 = iA03 + iA00;
                    int i3 = this.A04;
                    float fMax = Math.max(1.0f, (this.A05 + i3) / iA00);
                    int i4 = (int) (0.0f / fMax);
                    int i5 = (int) (i3 / fMax);
                    int i6 = i - iA03;
                    int i7 = i2 - i5;
                    if (i6 < i4) {
                        this.A02 = C0RG.A00;
                        f = i6;
                        f2 = i4;
                    } else if (i < i7) {
                        this.A02 = C0RG.A01;
                        f = i - (iA03 + i4);
                        f2 = (i2 - iA03) - (i5 + i4);
                    } else {
                        this.A02 = C0RG.A0C;
                        f = i - i7;
                        f2 = i5;
                    }
                    this.A00 = f / f2;
                    if (c53765Qac.A04) {
                        QHR qhr = this.A03;
                        int i8 = this.A01;
                        C24750yX.A0G(qhr, 0);
                        if (C0DB.A01(c53765Qac.A03)) {
                            return;
                        }
                        ImmutableList immutableList = c53765Qac.A03;
                        if (immutableList == null) {
                            throw AnonymousClass001.A0O();
                        }
                        MusicLyricsLineModel musicLyricsLineModel = (MusicLyricsLineModel) AbstractC93744aC.A0g(immutableList, i8);
                        C24750yX.A0G(musicLyricsLineModel, 1);
                        ImmutableList immutableList2 = musicLyricsLineModel.A02;
                        C24750yX.A0C(immutableList2);
                        int i9 = i - musicLyricsLineModel.A01;
                        qhr.A00 = 0.0f;
                        qhr.A01 = 0;
                        int size = immutableList2.size();
                        if (size != 0) {
                            int i10 = QCb.A01;
                            if (i10 > 0 && i10 < immutableList2.size() && i9 >= ((MusicLyricsLineWordOffsetsModel) immutableList2.get(QCb.A01)).A04) {
                                qhr.A01 = QCb.A01;
                            }
                            int size2 = qhr.A01;
                            while (true) {
                                if (size2 >= size) {
                                    qhr.A00 = 1.0f;
                                    size2 = immutableList2.size();
                                    break;
                                }
                                MusicLyricsLineWordOffsetsModel musicLyricsLineWordOffsetsModel = (MusicLyricsLineWordOffsetsModel) immutableList2.get(size2);
                                int i11 = musicLyricsLineWordOffsetsModel.A01;
                                if (i9 > i11) {
                                    size2++;
                                } else {
                                    int i12 = musicLyricsLineWordOffsetsModel.A04;
                                    if (i9 >= i12) {
                                        qhr.A00 = (i9 - i12) / (i11 - i12 != 0 ? r2 : 1);
                                    } else {
                                        if (size2 <= 0) {
                                            qhr.A00 = 0.0f;
                                            qhr.A01 = 0;
                                            QCb.A01 = 0;
                                            return;
                                        }
                                        qhr.A00 = 1.0f;
                                    }
                                }
                            }
                            qhr.A01 = size2;
                            QCb.A01 = size2;
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.A01 = c53765Qac.A01() - 1;
                num = C0RG.A0C;
            }
            this.A02 = num;
            this.A00 = 1.0f;
        } catch (Exception e) {
            Integer numValueOf = Integer.valueOf(i);
            C52665PrH c52665PrH2 = this.A06.A02;
            C18960nH.A0M("PhraseProgressCalculator", "Error finding line for currentTimeMs: %d for songId: %s, title: %s, artist: %s", e, numValueOf, c52665PrH2.A04, c52665PrH2.A05, c52665PrH2.A02);
        }
    }
}
