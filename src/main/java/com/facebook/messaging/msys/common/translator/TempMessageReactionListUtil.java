package com.facebook.messaging.msys.common.translator;

import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.google.common.collect.ImmutableList;
import p000X.C184528m4;
import p000X.C5QF;

/* loaded from: classes5.dex */
public abstract class TempMessageReactionListUtil {
    public static void A00(C5QF c5qf, C184528m4 c184528m4) {
        if (c184528m4 == null || c184528m4.mResultSet.getCount() == 0) {
            return;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        int i = 0;
        for (int i2 = 0; i2 < c184528m4.mResultSet.getCount(); i2++) {
            String string = c184528m4.mResultSet.getString(i2, 4);
            String string2 = c184528m4.mResultSet.getString(i2, 5);
            int i3 = (int) c184528m4.mResultSet.getLong(i2, 1);
            if (string != null) {
                builder.add((Object) new MessageReactionCount(string, null, string2, i3, 0L, c184528m4.mResultSet.getBoolean(i2, 3)));
                i += i3;
            }
        }
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild.isEmpty()) {
            return;
        }
        ImmutableList.m410of();
        c5qf.A0l = new MessageReactionsCount(immutableListBuild, i, false);
    }
}
