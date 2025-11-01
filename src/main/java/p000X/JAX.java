package p000X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.Timer;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JAX {
    public LithoView A00;
    public InterfaceC44276Ktx A01;
    public J56 A02;
    public MusicData A03;
    public PlayerOrigin A04;
    public Integer A05;

    public void A00() {
        MusicData musicData = this.A03;
        if (musicData != null) {
            String strValueOf = String.valueOf(musicData.A01);
            PlayerOrigin playerOrigin = this.A04;
            NotesMusicGrootComponent$Companion.A03(playerOrigin, strValueOf);
            Integer num = this.A05;
            if (num != null) {
                int iIntValue = num.intValue();
                NotesMusicGrootComponent$Companion.A04(playerOrigin, String.valueOf(musicData.A01), iIntValue);
                J56 j56 = this.A02;
                if (j56 != null) {
                    long j = j56.A00;
                    long j2 = j56.A01;
                    long j3 = (j + j2) - iIntValue;
                    if (j3 <= 0) {
                        j56.A02.Csy(j, j2);
                    } else {
                        Timer timer = j56.A03;
                        if (timer != null) {
                            timer.cancel();
                        }
                        Timer timer2 = new Timer();
                        j56.A03 = timer2;
                        timer2.schedule(new C43291KcL(j56), j3);
                    }
                }
                this.A05 = null;
            }
        }
    }

    public void A01() {
        MusicData musicData = this.A03;
        if (musicData != null) {
            NotesMusicGrootComponent$Companion.A00(this.A04, String.valueOf(musicData.A01));
        }
        this.A05 = null;
        J56 j56 = this.A02;
        if (j56 != null) {
            Timer timer = j56.A03;
            if (timer != null) {
                timer.cancel();
            }
            j56.A03 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(FbUserSession fbUserSession, MusicData musicData, long j, long j2, boolean z) {
        String str;
        J56 j56;
        this.A05 = null;
        MusicData musicData2 = this.A03;
        if (musicData2 != null) {
            if (musicData2.A01 != musicData.A01) {
                str = musicData2.A0A;
            }
            NotesMusicGrootComponent$Companion.A04(this.A04, String.valueOf(musicData.A01), (int) j);
            A00();
            this.A03 = musicData;
            this.A01 = new C42548KBu(fbUserSession, this, musicData);
            j56 = this.A02;
            if (j56 != null) {
                Timer timer = j56.A03;
                if (timer != null) {
                    timer.cancel();
                }
                j56.A03 = null;
            }
            if (z) {
                this.A02 = null;
                return;
            }
            InterfaceC44276Ktx interfaceC44276Ktx = this.A01;
            C24750yX.A0G(interfaceC44276Ktx, 1);
            J56 j562 = new J56();
            j562.A02 = interfaceC44276Ktx;
            j562.A00 = j;
            j562.A01 = j2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = j562;
            Timer timer2 = j562.A03;
            if (timer2 != null) {
                timer2.cancel();
            }
            Timer timer3 = new Timer();
            j562.A03 = timer3;
            timer3.schedule(new C43291KcL(j562), j2);
            return;
        }
        str = null;
        String str2 = musicData.A0A;
        if (C24750yX.areEqual(str, str2)) {
            NotesMusicGrootComponent$Companion.A04(this.A04, String.valueOf(musicData.A01), (int) j);
            A00();
        } else {
            A01();
            String strValueOf = String.valueOf(musicData.A01);
            this.A00.A10(new C9OB(this.A04, NotesMusicGrootComponent$Companion.A01(fbUserSession, strValueOf, str2), null, true, true));
            LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this.A00);
            if (lifecycleOwner != null) {
                AbstractC42681u7.A02(null, null, new C29048DmA(this, musicData, fbUserSession, null, 4, j), AbstractC43061un.A00(lifecycleOwner, AbstractC43031uk.A01()), 3);
            } else {
                NotesMusicGrootComponent$Companion.A04(this.A04, strValueOf, (int) j);
            }
        }
        this.A03 = musicData;
        this.A01 = new C42548KBu(fbUserSession, this, musicData);
        j56 = this.A02;
        if (j56 != null) {
        }
        if (z) {
        }
    }
}
