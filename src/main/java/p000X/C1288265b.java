package p000X;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.zip.ZipInputStream;

/* renamed from: X.65b */
/* loaded from: classes4.dex */
public final class C1288265b {
    public MediaPlayer A00;
    public InterfaceC76673fl A01;
    public boolean A02 = false;
    public boolean A03;
    public final Context A04;
    public final Handler A05;
    public final C1CI A06;
    public final ExecutorService A07;
    public volatile L8G A08;

    public C1288265b(C45U c45u) {
        this.A01 = c45u.BBz();
        Context context = (Context) AbstractC272018e.A09(null, 66026);
        C1CI c1ci = (C1CI) C272118f.A01(16424);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
        this.A04 = context;
        this.A06 = c1ci;
        this.A07 = executorService;
        this.A05 = new Handler(Looper.getMainLooper());
    }

    public static void A00(Uri uri, FbUserSession fbUserSession, C1288265b c1288265b, float f, int i) {
        boolean z = true;
        try {
            if (uri != null) {
                MediaPlayer mediaPlayer = new MediaPlayer();
                c1288265b.A00 = mediaPlayer;
                mediaPlayer.setDataSource(c1288265b.A04, uri);
            } else {
                c1288265b.A00 = MediaPlayer.create(c1288265b.A04, 1);
                z = false;
            }
            c1288265b.A01(fbUserSession, f, i, z);
        } catch (Throwable th) {
            C18960nH.A05(C1288265b.class, "MediaPlayer create failed: ", th);
        }
    }

    private void A01(final FbUserSession fbUserSession, float f, int i, boolean z) throws IllegalStateException, IOException, IllegalArgumentException {
        MediaPlayer mediaPlayer = this.A00;
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        builder.setLegacyStreamType(i);
        mediaPlayer.setAudioAttributes(builder.build());
        this.A00.setLooping(this.A02);
        this.A00.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.65c
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer2) {
                C1288265b.A02(fbUserSession, this);
            }
        });
        this.A00.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: X.65d
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer2, int i2, int i3) {
                C1288265b.A02(fbUserSession, this);
                return false;
            }
        });
        if (z) {
            this.A00.prepare();
        }
        this.A00.setVolume(f, f);
        this.A00.start();
    }

    public static void A02(FbUserSession fbUserSession, C1288265b c1288265b) {
        if (c1288265b.A03) {
            c1288265b.A07.execute(new OCH(fbUserSession, c1288265b));
        } else {
            A05(c1288265b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x00d1 A[Catch: IOException -> 0x00f1, all -> 0x00ff, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x00f1, blocks: (B:154:0x0069, B:179:0x00d1, B:198:0x00ed, B:199:0x00f0), top: B:212:0x0069 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(FbUserSession fbUserSession, C1288265b c1288265b, float f, int i, int i2) {
        AssetFileDescriptor assetFileDescriptorOpenRawResourceFd;
        FileDescriptor fd;
        InputStream inputStreamOpenRawResource;
        ZipInputStream zipInputStream;
        FileInputStream fileInputStream;
        try {
            Context context = c1288265b.A04;
            C24750yX.A0G(context, 0);
            try {
                inputStreamOpenRawResource = context.getResources().openRawResource(i);
                try {
                    zipInputStream = new ZipInputStream(inputStreamOpenRawResource);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } catch (IOException unused) {
                assetFileDescriptorOpenRawResourceFd = null;
            }
            try {
                if (zipInputStream.getNextEntry() == null) {
                    assetFileDescriptorOpenRawResourceFd = context.getResources().openRawResourceFd(i);
                    zipInputStream.close();
                    if (inputStreamOpenRawResource != null) {
                        inputStreamOpenRawResource.close();
                    }
                } else {
                    zipInputStream.close();
                    if (inputStreamOpenRawResource != null) {
                        inputStreamOpenRawResource.close();
                    }
                    assetFileDescriptorOpenRawResourceFd = null;
                }
                if (assetFileDescriptorOpenRawResourceFd != null) {
                    try {
                        MediaPlayer mediaPlayer = new MediaPlayer();
                        c1288265b.A00 = mediaPlayer;
                        mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                        c1288265b.A01(fbUserSession, f, i2, true);
                        assetFileDescriptorOpenRawResourceFd.close();
                        return;
                    } catch (Throwable th2) {
                        try {
                            assetFileDescriptorOpenRawResourceFd.close();
                        } catch (Throwable unused2) {
                        }
                        throw th2;
                    }
                }
                try {
                    inputStreamOpenRawResource = context.getResources().openRawResource(i);
                    try {
                        zipInputStream = new ZipInputStream(inputStreamOpenRawResource);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } finally {
                        }
                    }
                } catch (IOException unused3) {
                    fd = null;
                }
                try {
                    zipInputStream.getNextEntry();
                    String strA0V = AbstractC10760Rg.A0V("sound_", i);
                    File fileStreamPath = context.getFileStreamPath(strA0V);
                    if (fileStreamPath.exists()) {
                        try {
                            fileInputStream = new FileInputStream(fileStreamPath);
                        } catch (IOException unused4) {
                            fileStreamPath.delete();
                        }
                        try {
                            fd = fileInputStream.getFD();
                            fileInputStream.close();
                            zipInputStream.close();
                            if (inputStreamOpenRawResource != null) {
                                inputStreamOpenRawResource.close();
                            }
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } finally {
                            }
                        }
                    } else {
                        FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(strA0V, 0);
                        try {
                            C24750yX.A0F(fileOutputStreamOpenFileOutput);
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i3 = zipInputStream.read(bArr);
                                if (i3 == -1) {
                                    break;
                                } else {
                                    fileOutputStreamOpenFileOutput.write(bArr, 0, i3);
                                }
                            }
                            if (fileOutputStreamOpenFileOutput != null) {
                                fileOutputStreamOpenFileOutput.close();
                            }
                            fileInputStream = new FileInputStream(context.getFileStreamPath(strA0V));
                            try {
                                fd = fileInputStream.getFD();
                                fileInputStream.close();
                                zipInputStream.close();
                                if (inputStreamOpenRawResource != null) {
                                }
                            } finally {
                            }
                        } finally {
                        }
                    }
                    MediaPlayer mediaPlayer2 = new MediaPlayer();
                    c1288265b.A00 = mediaPlayer2;
                    mediaPlayer2.setDataSource(fd);
                    c1288265b.A01(fbUserSession, f, i2, true);
                } finally {
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } catch (Throwable unused5) {
        }
    }

    public static void A04(FbUserSession fbUserSession, C1288265b c1288265b, String str, float f, int i) {
        boolean z = true;
        try {
            if (str != null) {
                MediaPlayer mediaPlayer = new MediaPlayer();
                c1288265b.A00 = mediaPlayer;
                mediaPlayer.setDataSource(str);
            } else {
                c1288265b.A00 = MediaPlayer.create(c1288265b.A04, 1);
                z = false;
            }
            c1288265b.A01(fbUserSession, f, i, z);
        } catch (Throwable th) {
            C18960nH.A05(C1288265b.class, "MediaPlayer create failed: ", th);
        }
    }

    public static void A05(final C1288265b c1288265b) {
        MediaPlayer mediaPlayer = c1288265b.A00;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.reset();
                c1288265b.A00.release();
                c1288265b.A00 = null;
            } catch (Throwable th) {
                C18960nH.A05(C1288265b.class, "MediaPlayer release failed: ", th);
            }
        }
        final L8G l8g = c1288265b.A08;
        if (l8g != null) {
            c1288265b.A05.post(new Runnable() { // from class: X.65e
                public static final String __redex_internal_original_name = "SoundPlayer$9";

                @Override // java.lang.Runnable
                public void run() {
                    L8G l8g2 = l8g;
                    l8g2.A00.remove(c1288265b);
                }
            });
        }
    }

    @NeverInline
    public void A06() {
        MediaPlayer mediaPlayer = this.A00;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
            } catch (Throwable th) {
                C18960nH.A05(C1288265b.class, "MediaPlayer failed to stop: %s", th);
            }
        }
        A02(C1BN.A08(AbstractC272018e.A09(this.A01, 65552)), this);
    }

    public void A07(int i, float f) {
        A09(C1BN.A08(AbstractC272018e.A09(this.A01, 65552)), f, i, 1);
    }

    public void A08(Uri uri, float f, int i) {
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A09(this.A01, 65552));
        if (!this.A06.A0A()) {
            A00(uri, fbUserSessionA08, this, f, i);
            return;
        }
        try {
            this.A07.execute(new OFZ(uri, fbUserSessionA08, this, f, i));
        } catch (RejectedExecutionException e) {
            C18960nH.A06(C1288265b.class, "Attempt to play sound rejected by executor service", e);
        }
    }

    public void A09(FbUserSession fbUserSession, float f, int i, int i2) {
        if (!this.A06.A0A()) {
            A03(fbUserSession, this, f, i, i2);
            return;
        }
        try {
            this.A07.execute(new RunnableC50167OFb(fbUserSession, this, f, i, i2));
        } catch (RejectedExecutionException e) {
            C18960nH.A06(C1288265b.class, "Attempt to play sound rejected by executor service", e);
        }
    }
}
