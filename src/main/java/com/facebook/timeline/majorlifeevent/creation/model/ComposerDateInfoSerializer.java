package com.facebook.timeline.majorlifeevent.creation.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC50866Og1;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes10.dex */
public class ComposerDateInfoSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new ComposerDateInfoSerializer(), ComposerDateInfo.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        ComposerDateInfo composerDateInfo = (ComposerDateInfo) obj;
        if (composerDateInfo == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerDateInfo.startDate, "start_date");
        AbstractC50866Og1.A1I(c4mk, "is_current", composerDateInfo.isCurrent);
    }
}
