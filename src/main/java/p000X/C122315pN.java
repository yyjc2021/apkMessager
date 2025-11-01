package p000X;

import android.graphics.Typeface;
import android.net.Uri;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.font.FontAsset;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.util.Map;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* renamed from: X.5pN */
/* loaded from: classes4.dex */
public final class C122315pN {
    public final C0M4 A03 = C271818c.A00(16397);
    public final C122325pO A02 = (C122325pO) C272118f.A01(49726);
    public final C122345pQ A01 = (C122345pQ) C272118f.A01(49728);
    public final LruCache A00 = new LruCache(20);

    /* JADX WARN: Removed duplicated region for block: B:58:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture A00(final FbUserSession fbUserSession, FontAsset fontAsset) {
        ListenableFuture listenableFutureSubmit;
        C114045Wp c114045Wp;
        Uri uriFromFile;
        String str = fontAsset.A00;
        if (str == null) {
            str = "";
        }
        String str2 = fontAsset.A02;
        if (str2 == null) {
            str2 = "";
        }
        final C122375pU c122375pU = new C122375pU();
        c122375pU.A00 = AbstractC10760Rg.A0k(str, "_", str2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Object obj = this.A00.get(c122375pU);
        if (obj != null) {
            return new C1FJ(obj);
        }
        String str3 = fontAsset.A01;
        final String str4 = str3 != null ? str3 : "";
        C122345pQ c122345pQ = this.A01;
        if (!c122345pQ.A01(c122375pU) || (c114045Wp = (C114045Wp) c122345pQ.A01.BAh(c122375pU.A00())) == null) {
            final C122325pO c122325pO = this.A02;
            Map map = c122325pO.A04;
            Reference reference = (Reference) map.get(c122375pU);
            if (reference == null || (listenableFutureSubmit = (ListenableFuture) reference.get()) == null) {
                C0M4 c0m4 = c122325pO.A01;
                listenableFutureSubmit = ((AnonymousClass469) c0m4.get()).submit(new Callable() { // from class: X.5pV
                    @Override // java.util.concurrent.Callable
                    public /* bridge */ /* synthetic */ Object call() {
                        final C122325pO c122325pO2 = c122325pO;
                        final C122375pU c122375pU2 = c122375pU;
                        String str5 = str4;
                        ImmutableMap immutableMap = C112425Or.A06;
                        Uri uriA04 = null;
                        try {
                            uriA04 = C0C4.A04(str5);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        Preconditions.checkNotNull(uriA04);
                        try {
                            return c122325pO2.A03.A02(new C112425Or(uriA04, AbstractC93744aC.A0C(c122325pO2), new InterfaceC162827jS(c122375pU2, c122325pO2) { // from class: X.5pX
                                public final C122375pU A00;
                                public final /* synthetic */ C122325pO A01;

                                {
                                    this.A01 = c122325pO2;
                                    this.A00 = c122375pU2;
                                }

                                @Override // p000X.InterfaceC162827jS
                                public /* bridge */ /* synthetic */ Object BQp(InputStream inputStream, Integer num, long j) throws IOException {
                                    boolean z;
                                    C122325pO c122325pO3 = this.A01;
                                    C122345pQ c122345pQ2 = c122325pO3.A02;
                                    C122375pU c122375pU3 = this.A00;
                                    C114045Wp c114045Wp2 = (C114045Wp) c122345pQ2.A00(c122375pU3, inputStream);
                                    inputStream.close();
                                    File file = c114045Wp2.A00;
                                    if (file.exists()) {
                                        try {
                                            Typeface.createFromFile(file);
                                            z = true;
                                        } catch (Exception e) {
                                            AbstractC19000nL.A04(C122325pO.__redex_internal_original_name, "Failed to validate font file", e);
                                            z = false;
                                        }
                                        if (z) {
                                            return Uri.fromFile(file);
                                        }
                                    }
                                    C18N.A0I(c122325pO3.A00).DBI(C122325pO.__redex_internal_original_name, AnonymousClass001.A0Z(c122375pU3, "Invalid font file: ", AnonymousClass001.A0k()));
                                    throw new IOException();
                                }
                            }));
                        } catch (IOException e) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Error in fetchFontResource: ");
                            sbA0k.append(str5);
                            C18N.A0I(c122325pO2.A00).softReport(C122325pO.__redex_internal_original_name, AnonymousClass001.A0Z(c122375pU2, ", ", sbA0k), e);
                            Throwables.propagate(e);
                            throw C0RU.createAndThrow();
                        }
                    }
                });
                C1E6.A0C(c0m4, new AnonymousClass949(c122325pO, c122375pU, 4), listenableFutureSubmit);
                map.put(c122375pU, AbstractC93734aB.A1C(listenableFutureSubmit));
            }
        } else {
            File file = c114045Wp.A00;
            if (file.exists() && (uriFromFile = Uri.fromFile(file)) != null) {
                listenableFutureSubmit = new C1FJ(uriFromFile);
            }
        }
        return C2AA.A02(new Function() { // from class: X.5pW
            @Override // com.google.common.base.Function
            public /* bridge */ /* synthetic */ Object apply(Object obj2) {
                Uri uri = (Uri) obj2;
                Preconditions.checkNotNull(uri);
                C122315pN c122315pN = this;
                C122375pU c122375pU2 = c122375pU;
                Preconditions.checkNotNull(c122375pU2);
                Preconditions.checkNotNull(uri);
                Preconditions.checkNotNull(uri.getPath());
                Typeface typefaceCreateFromFile = Typeface.createFromFile(AnonymousClass001.A0G(uri.getPath()));
                c122315pN.A00.put(c122375pU2, typefaceCreateFromFile);
                return typefaceCreateFromFile;
            }
        }, listenableFutureSubmit, C18N.A14(this.A03));
    }
}
