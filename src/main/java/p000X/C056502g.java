package p000X;

import android.os.FileObserver;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.02g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C056502g extends C0RQ implements Function1 {
    public final /* synthetic */ String $name;
    public final /* synthetic */ C056302e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C056502g(C056302e c056302e, String str) {
        super(1);
        this.$name = str;
        this.this$0 = c056302e;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        final String str = this.$name;
        final C056302e c056302e = this.this$0;
        return new C056902k(str, c056302e.A04, new InterfaceC12750aj() { // from class: X.02j
            public volatile File A00;

            /* JADX WARN: Removed duplicated region for block: B:40:0x00a3 A[Catch: all -> 0x00bb, TryCatch #0 {, blocks: (B:29:0x0075, B:35:0x0081, B:37:0x0089, B:38:0x009b, B:40:0x00a3, B:41:0x00a7, B:43:0x00ad), top: B:56:0x0075 }] */
            @Override // p000X.InterfaceC12750aj
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ Object get() {
                boolean z;
                if (this.A00 == null) {
                    final C056302e c056302e2 = c056302e;
                    final String str2 = str;
                    synchronized (this) {
                        if (this.A00 == null) {
                            C24750yX.A0G(str2, 0);
                            File file = new File((File) c056302e2.A05.get(), str2);
                            File parentFile = file.getParentFile();
                            if (parentFile == null) {
                                throw AnonymousClass001.A0J("expecting a file which is always under some dir");
                            }
                            if (parentFile.exists()) {
                                if (!parentFile.isDirectory()) {
                                    C18960nH.A0O("LightSharedPreferencesFactory", "Failed to create directory %s. It is an existing *file*.", parentFile.getAbsolutePath());
                                }
                            } else if (!parentFile.mkdirs() && !parentFile.exists()) {
                                C18960nH.A0N("LightSharedPreferencesFactory", "Failed to create directory %s for %s", parentFile.getAbsolutePath(), file.getName());
                            }
                            this.A00 = file;
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (z) {
                        String strA01 = AbstractC056202d.A01();
                        Map map = c056302e2.A01;
                        synchronized (map) {
                            if (map.containsKey(str2)) {
                                if (strA01 != null) {
                                    if (c056302e2.A03.contains(strA01)) {
                                    }
                                }
                            } else if (strA01 != null) {
                                if (c056302e2.A03.contains(strA01)) {
                                    final String path = ((File) get()).getPath();
                                    map.put(str2, new FileObserver(path) { // from class: X.0n6
                                        @Override // android.os.FileObserver
                                        public void onEvent(int i, String str3) {
                                            C056302e c056302e3 = c056302e2;
                                            String str4 = str2;
                                            (C056302e.A08 ? C056302e.A09 : c056302e3.A02).put(str4, new C056902k(str4, c056302e3.A04, this, c056302e3.A00, c056302e3.A06));
                                        }
                                    });
                                }
                                if (c056302e2.A03.contains(strA01)) {
                                    Iterator itA12 = AnonymousClass001.A12(map);
                                    while (itA12.hasNext()) {
                                        ((FileObserver) AnonymousClass001.A13(itA12).getValue()).startWatching();
                                    }
                                }
                            }
                        }
                    }
                }
                File file2 = this.A00;
                if (file2 != null) {
                    return file2;
                }
                throw AnonymousClass001.A0P("File is null");
            }
        }, c056302e.A00, c056302e.A06);
    }
}
