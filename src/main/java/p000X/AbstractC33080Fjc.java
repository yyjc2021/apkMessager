package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Fjc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33080Fjc {
    public static String A00(EnumC28011By enumC28011By, ThreadKey threadKey) {
        if (threadKey != null) {
            return threadKey.A0z();
        }
        if (enumC28011By != null) {
            return enumC28011By.dbName;
        }
        throw AnonymousClass001.A0L("Either folder or parentThreadKey has to be set");
    }
}
