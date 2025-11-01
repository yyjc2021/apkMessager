package p000X;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.2tH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC63072tH {
    public static final AtomicReference A05 = new AtomicReference();
    public final C4DJ A00;
    public final Locale A01;
    public final Context A02;
    public volatile C1G3 A03;
    public volatile C1G3 A04;

    public AbstractC63072tH(Context context, C4DJ c4dj, Locale locale) {
        C18Q.A0W(context, locale, c4dj);
        this.A02 = context;
        this.A01 = locale;
        this.A00 = c4dj;
    }

    public static final C1GR A00(AbstractC63072tH abstractC63072tH, String str) {
        C02M.A05("FrscLanguagePackLoaderImpl.loadStrings", 933060308);
        try {
            C02M.A05(str, -93476580);
            try {
                InputStream inputStreamOpen = abstractC63072tH.A02.getAssets().open(AbstractC10760Rg.A0k("strings/", str, ".frsc"));
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    C0DY.A00(inputStreamOpen, byteArrayOutputStream);
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
                    if (byteBufferWrap == null) {
                        C24750yX.A08();
                        throw C0RU.createAndThrow();
                    }
                    C1GR c1gr = new C1GR(new C1GP(byteBufferWrap, str), abstractC63072tH.A00, "frsc");
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    C02M.A00(380949576);
                    C02M.A00(1406740184);
                    return c1gr;
                } finally {
                }
            } catch (IOException unused) {
                C02M.A00(-2023221351);
                C02M.A00(-565289211);
                return null;
            } catch (Throwable th) {
                C02M.A00(-1886043128);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(1940167426);
            throw th2;
        }
    }

    public MappedByteBuffer A01() {
        C35S c35s = (C35S) this;
        C02M.A05("XzFrscLanguagePackLoaderImpl.<get-englishStringsBuffer>", 571117974);
        try {
            try {
                File fileAZS = c35s.A01.AZS(573671032);
                File fileA0F = AnonymousClass001.A0F(fileAZS, "uncompressed_default.frsc.xz");
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Executor executor = C0EM.A07;
                Context context = c35s.A00;
                arrayListA0t.add(new C0EP("strings/default.frsc.checksum", "uncompressed_default.frsc.checksum"));
                arrayListA0t.add(new C0EQ("strings/default.frsc.xz", "uncompressed_default.frsc.xz"));
                for (int i = 0; i < arrayListA0t.size(); i++) {
                    AbstractC16240gi abstractC16240gi = (AbstractC16240gi) arrayListA0t.get(i);
                    abstractC16240gi.A00 = AnonymousClass001.A0F(fileAZS, abstractC16240gi.A01);
                }
                new C0EM(context, fileAZS, "DefaultFrscUnpacker", arrayListA0t, executor).A03();
                MappedByteBuffer map = new RandomAccessFile(fileA0F, "r").getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, fileA0F.length());
                C24750yX.A0F(map);
                C02M.A00(-321057575);
                return map;
            } catch (IOException e) {
                throw C18N.A0r(AbstractC10760Rg.A0W("Error loading default.frsc.xz. Free disk space = ", new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes()), e);
            }
        } catch (Throwable th) {
            C02M.A00(-143185620);
            throw th;
        }
    }
}
