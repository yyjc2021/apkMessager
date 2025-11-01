package p000X;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import com.facebook.messenger.plugins.entityenrichmentplugin.EntityEnrichmentPluginPostmailbox;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "androidx.room.util.DBUtil__DBUtil_androidKt", m489f = "DBUtil.android.kt", i = {1, 1, 1, 1}, m490l = {245, 247, 247}, m491m = "performSuspending", n = {EntityEnrichmentPluginPostmailbox.DB_FILE_EXTENSION, "block", "isReadOnly", "inTransaction"}, s = {"L$0", "L$1", "Z$0", "Z$1"})
/* renamed from: X.4tG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C103784tG extends C0M7 {
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;

    public C103784tG(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DBUtil__DBUtil_androidKt.A01(null, this, null, false, false);
    }
}
