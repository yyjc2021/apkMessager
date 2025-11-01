package com.facebook.graphql.fleetbeacon;

import p000X.AbstractC46697MMc;
import p000X.C0RU;
import p000X.C47824Mor;
import p000X.C4LW;
import p000X.MMY;

/* loaded from: classes9.dex */
public abstract class FleetBeaconPublish {
    public final AbstractC46697MMc fleetBeaconSubscribeAndPublish;
    public final MMY issuePublishSuccessTimer;

    public FleetBeaconPublish(AbstractC46697MMc abstractC46697MMc) {
        throw C0RU.createAndThrow();
    }

    public abstract C47824Mor getIssuePublishSuccessTimerListener();

    public abstract C4LW getMutationCallback();

    public abstract void issuePublishes();
}
