package p000X;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;

/* renamed from: X.1J3 */
/* loaded from: classes2.dex */
public final class C1J3 {
    public static final Comparator A01 = C1J6.A00;
    public final Context A00;

    public C1J3(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    public ObjectInputStream A00(String str) {
        File fileA00 = AbstractC14970eT.A00(this.A00, 1045170971);
        String str2 = String.format(Locale.US, "qpl_sampling_config_v2.%s", Arrays.copyOf(new Object[]{str}, 1));
        C24750yX.A0C(str2);
        return new ObjectInputStream(new BufferedInputStream(new FileInputStream(new File(fileA00, str2))));
    }

    public ObjectOutputStream A01(final String str) throws IOException {
        final File fileA00 = AbstractC14970eT.A00(this.A00, 1045170971);
        final File fileA0F = AnonymousClass001.A0F(fileA00, C18N.A0x(Locale.US, "qpl_sampling_config_v2_%s.tmp", Arrays.copyOf(new Object[]{str}, 1)));
        if (fileA00.exists() || fileA00.mkdirs()) {
            return new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(fileA0F, fileA00, str) { // from class: X.38H
                public final /* synthetic */ File A00;
                public final /* synthetic */ File A01;
                public final /* synthetic */ String A02;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fileA0F);
                    this.A01 = fileA0F;
                    this.A02 = str;
                    this.A00 = fileA00;
                }

                @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    int length;
                    super.close();
                    String strA0x = C18N.A0x(Locale.US, "qpl_sampling_config_v2.%s", Arrays.copyOf(new Object[]{this.A02}, 1));
                    File file = this.A01;
                    File file2 = this.A00;
                    if (!file.renameTo(AnonymousClass001.A0F(file2, strA0x))) {
                        throw AnonymousClass001.A0H("Failed to rename file");
                    }
                    File[] fileArrListFiles = file2.listFiles();
                    if (fileArrListFiles == null || (length = fileArrListFiles.length) <= 5) {
                        return;
                    }
                    Arrays.sort(fileArrListFiles, C1J3.A01);
                    int i = length - 5;
                    for (int i2 = 0; i2 < i; i2++) {
                        fileArrListFiles[i2].delete();
                    }
                }
            }));
        }
        throw AnonymousClass001.A0H("Failed to create storage dir");
    }
}
